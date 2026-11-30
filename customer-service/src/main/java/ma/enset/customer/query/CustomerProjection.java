package ma.enset.customer.query;

import ma.enset.customer.domain.CustomerStatus;
import ma.enset.customer.event.CustomerAddressChanged;
import ma.enset.customer.event.CustomerCreated;
import ma.enset.customer.event.CustomerDeactivated;
import ma.enset.customer.event.CustomerDeleted;
import ma.enset.customer.event.CustomerDetailsUpdated;
import ma.enset.customer.event.CustomerReactivated;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Projection CQRS query side. Consume les événements Axon et met à jour la read model MySQL.
 * Event handlers IDEMPOTENTS (eventual consistency).
 */
@Component
public class CustomerProjection {

    private final CustomerRepository repository;

    public CustomerProjection(CustomerRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    @Transactional
    public void on(CustomerCreated event) {
        CustomerView view = new CustomerView(
                event.customerId(),
                event.name(),
                event.email(),
                event.address(),
                event.status() == null ? CustomerStatus.ACTIVE : event.status(),
                event.createdAt(),
                event.createdAt()
        );
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(CustomerDetailsUpdated event) {
        repository.findById(event.customerId()).ifPresent(view -> {
            view.setName(event.name());
            view.setEmail(event.email());
            view.setUpdatedAt(event.updatedAt());
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(CustomerAddressChanged event) {
        repository.findById(event.customerId()).ifPresent(view -> {
            view.setAddress(event.address());
            view.setUpdatedAt(event.updatedAt());
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(CustomerDeactivated event) {
        repository.findById(event.customerId()).ifPresent(view -> {
            view.setStatus(CustomerStatus.DEACTIVATED);
            view.setUpdatedAt(event.updatedAt());
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(CustomerReactivated event) {
        repository.findById(event.customerId()).ifPresent(view -> {
            view.setStatus(CustomerStatus.ACTIVE);
            view.setUpdatedAt(event.updatedAt());
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(CustomerDeleted event) {
        repository.findById(event.customerId()).ifPresent(view -> {
            view.setStatus(CustomerStatus.DELETED);
            view.setUpdatedAt(event.deletedAt());
            repository.save(view);
            // Selon le besoin : repository.delete(view) pour suppression physique de la projection.
        });
    }
}
