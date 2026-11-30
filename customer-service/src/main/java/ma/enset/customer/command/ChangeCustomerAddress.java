package ma.enset.customer.command;

import ma.enset.customer.domain.Address;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Command : changer l'adresse d'un client.
 */
public record ChangeCustomerAddress(
        @TargetAggregateIdentifier String customerId,
        Address address
) {
}
