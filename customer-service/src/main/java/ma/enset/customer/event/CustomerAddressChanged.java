package ma.enset.customer.event;

import ma.enset.customer.domain.Address;

import java.time.Instant;

/**
 * Event : l'adresse d'un client a changé.
 */
public record CustomerAddressChanged(
        String customerId,
        Address address,
        Instant updatedAt
) {
}
