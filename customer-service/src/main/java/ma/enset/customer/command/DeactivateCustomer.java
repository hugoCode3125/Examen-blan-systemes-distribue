package ma.enset.customer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : désactiver un client.
 */
public record DeactivateCustomer(
        @TargetAggregateIdentifier String customerId
) {
}
