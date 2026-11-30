package ma.enset.customer.event;

import ma.enset.customer.domain.Address;
import ma.enset.customer.domain.CustomerStatus;

import java.time.Instant;

/**
 * Event : un client a été créé. (passé, immuable, source de vérité ES)
 */
public record CustomerCreated(
        String customerId,
        String name,
        String email,
        Address address,
        CustomerStatus status,
        Instant createdAt
) {
}
