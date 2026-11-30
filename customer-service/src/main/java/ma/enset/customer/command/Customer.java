package ma.enset.customer.command;

import ma.enset.customer.domain.Address;
import ma.enset.customer.domain.CustomerStatus;
import ma.enset.customer.event.CustomerAddressChanged;
import ma.enset.customer.event.CustomerCreated;
import ma.enset.customer.event.CustomerDeactivated;
import ma.enset.customer.event.CustomerDeleted;
import ma.enset.customer.event.CustomerDetailsUpdated;
import ma.enset.customer.event.CustomerReactivated;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.Instant;
import java.util.Objects;

/**
 * Agrégat racine : Customer.
 * Côté COMMANDE uniquement. Reconstruit par replay d'événements (Event Sourcing).
 */
@Aggregate
public class Customer {

    @AggregateIdentifier
    private String customerId;

    private String name;
    private String email;
    private Address address;
    private CustomerStatus status;

    protected Customer() {
        // constructeur requis par Axon pour la reconstruction par replay
    }

    /* ----------------------------- Commands ----------------------------- */

    @CommandHandler
    public Customer(CreateCustomer command) {
        requireNonBlank(command.customerId(), "customerId");
        requireNonBlank(command.name(), "name");
        requireNonBlank(command.email(), "email");

        AggregateLifecycle.apply(new CustomerCreated(
                command.customerId(),
                command.name().trim(),
                command.email().trim().toLowerCase(),
                command.address(),
                CustomerStatus.ACTIVE,
                Instant.now()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerDetails command) {
        ensureNotDeleted();
        requireNonBlank(command.name(), "name");
        requireNonBlank(command.email(), "email");

        AggregateLifecycle.apply(new CustomerDetailsUpdated(
                customerId,
                command.name().trim(),
                command.email().trim().toLowerCase(),
                Instant.now()
        ));
    }

    @CommandHandler
    public void handle(ChangeCustomerAddress command) {
        ensureNotDeleted();
        Objects.requireNonNull(command.address(), "address must not be null");

        AggregateLifecycle.apply(new CustomerAddressChanged(
                customerId,
                command.address(),
                Instant.now()
        ));
    }

    @CommandHandler
    public void handle(DeactivateCustomer command) {
        ensureNotDeleted();
        if (status == CustomerStatus.DEACTIVATED) {
            return; // idempotent
        }
        AggregateLifecycle.apply(new CustomerDeactivated(customerId, Instant.now()));
    }

    @CommandHandler
    public void handle(ReactivateCustomer command) {
        ensureNotDeleted();
        if (status == CustomerStatus.ACTIVE) {
            return; // idempotent
        }
        AggregateLifecycle.apply(new CustomerReactivated(customerId, Instant.now()));
    }

    @CommandHandler
    public void handle(DeleteCustomer command) {
        ensureNotDeleted();
        AggregateLifecycle.apply(new CustomerDeleted(customerId, Instant.now()));
    }

    /* ----------------------- Event sourcing handlers --------------------- */

    @EventSourcingHandler
    public void on(CustomerCreated event) {
        this.customerId = event.customerId();
        this.name = event.name();
        this.email = event.email();
        this.address = event.address();
        this.status = event.status();
    }

    @EventSourcingHandler
    public void on(CustomerDetailsUpdated event) {
        this.name = event.name();
        this.email = event.email();
    }

    @EventSourcingHandler
    public void on(CustomerAddressChanged event) {
        this.address = event.address();
    }

    @EventSourcingHandler
    public void on(CustomerDeactivated event) {
        this.status = CustomerStatus.DEACTIVATED;
    }

    @EventSourcingHandler
    public void on(CustomerReactivated event) {
        this.status = CustomerStatus.ACTIVE;
    }

    @EventSourcingHandler
    public void on(CustomerDeleted event) {
        this.status = CustomerStatus.DELETED;
        AggregateLifecycle.markDeleted();
    }

    /* ------------------------------ helpers ----------------------------- */

    private void ensureNotDeleted() {
        if (status == CustomerStatus.DELETED) {
            throw new IllegalStateException("Customer " + customerId + " is deleted");
        }
    }

    private static void requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
    }
}
