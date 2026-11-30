package ma.enset.customer;

import ma.enset.customer.command.ChangeCustomerAddress;
import ma.enset.customer.command.CreateCustomer;
import ma.enset.customer.command.Customer;
import ma.enset.customer.command.DeactivateCustomer;
import ma.enset.customer.command.DeleteCustomer;
import ma.enset.customer.command.UpdateCustomerDetails;
import ma.enset.customer.domain.Address;
import ma.enset.customer.domain.CustomerStatus;
import ma.enset.customer.event.CustomerCreated;
import ma.enset.customer.event.CustomerDeactivated;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

/**
 * Tests de l'agrégat Customer (Event Sourcing) avec Axon AggregateTestFixture.
 */
class CustomerTest {

    private AggregateTestFixture<Customer> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(Customer.class);
    }

    private CustomerCreated created() {
        return new CustomerCreated(
                "c1", "Alice", "alice@example.com",
                new Address("1 rue X", "Casablanca", "20000", "MA"),
                CustomerStatus.ACTIVE, Instant.now());
    }

    @Test
    void createCustomer_successfullyAppliesEvent() {
        fixture.givenNoPriorActivity()
                .when(new CreateCustomer("c1", "Alice", "alice@example.com",
                        new Address("1 rue X", "Casablanca", "20000", "MA")))
                .expectSuccessfulHandlerExecution();
    }

    @Test
    void createCustomer_withBlankName_fails() {
        fixture.givenNoPriorActivity()
                .when(new CreateCustomer("c1", " ", "alice@example.com", null))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void updateDetails_successfullyAppliesEvent() {
        fixture.given(created())
                .when(new UpdateCustomerDetails("c1", "Alice B.", "alice.b@example.com"))
                .expectSuccessfulHandlerExecution();
    }

    @Test
    void changeAddress_successfullyAppliesEvent() {
        fixture.given(created())
                .when(new ChangeCustomerAddress("c1", new Address("2 rue Y", "Rabat", "10000", "MA")))
                .expectSuccessfulHandlerExecution();
    }

    @Test
    void deactivate_successfullyAppliesEvent() {
        fixture.given(created())
                .when(new DeactivateCustomer("c1"))
                .expectSuccessfulHandlerExecution();
    }

    @Test
    void deactivate_whenAlreadyDeactivated_isIdempotent() {
        fixture.given(created(), new CustomerDeactivated("c1", Instant.now()))
                .when(new DeactivateCustomer("c1"))
                .expectSuccessfulHandlerExecution()
                .expectNoEvents();
    }

    @Test
    void delete_successfullyAppliesEvent() {
        fixture.given(created())
                .when(new DeleteCustomer("c1"))
                .expectSuccessfulHandlerExecution();
    }
}
