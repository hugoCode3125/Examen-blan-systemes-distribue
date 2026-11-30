package ma.enset.customer.event;

import java.time.Instant;

/**
 * Event : un client a été désactivé.
 */
public record CustomerDeactivated(
        String customerId,
        Instant updatedAt
) {
}
