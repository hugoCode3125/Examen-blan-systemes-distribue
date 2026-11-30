package ma.enset.customer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : réactiver un client.
 */
public record ReactivateCustomer(
        @TargetAggregateIdentifier String customerId
) {
}
