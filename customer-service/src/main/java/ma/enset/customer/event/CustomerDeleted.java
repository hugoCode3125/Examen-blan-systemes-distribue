package ma.enset.customer.event;

import java.time.Instant;

/**
 * Event : un client a été supprimé.
 */
public record CustomerDeleted(
        String customerId,
        Instant deletedAt
) {
}
