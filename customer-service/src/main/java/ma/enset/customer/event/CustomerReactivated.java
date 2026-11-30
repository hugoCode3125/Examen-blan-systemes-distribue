package ma.enset.customer.event;

import java.time.Instant;

/**
 * Event : un client a été réactivé.
 */
public record CustomerReactivated(
        String customerId,
        Instant updatedAt
) {
}
