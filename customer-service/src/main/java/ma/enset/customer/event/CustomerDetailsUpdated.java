package ma.enset.customer.event;

import java.time.Instant;

/**
 * Event : les informations d'un client ont été mises à jour.
 */
public record CustomerDetailsUpdated(
        String customerId,
        String name,
        String email,
        Instant updatedAt
) {
}
