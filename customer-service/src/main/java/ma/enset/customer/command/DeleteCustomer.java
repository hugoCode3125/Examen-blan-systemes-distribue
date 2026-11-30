package ma.enset.customer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : supprimer (marquer comme supprimé) un client.
 */
public record DeleteCustomer(
        @TargetAggregateIdentifier String customerId
) {
}
