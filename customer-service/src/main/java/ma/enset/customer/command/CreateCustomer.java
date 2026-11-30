package ma.enset.customer.command;

import ma.enset.customer.domain.Address;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : créer un client.
 */
public record CreateCustomer(
        @TargetAggregateIdentifier String customerId,
        String name,
        String email,
        Address address
) {
}
