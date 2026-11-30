package ma.enset.customer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : mettre à jour les informations d'un client.
 */
public record UpdateCustomerDetails(
        @TargetAggregateIdentifier String customerId,
        String name,
        String email
) {
}
