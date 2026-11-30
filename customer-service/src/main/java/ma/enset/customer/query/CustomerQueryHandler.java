package ma.enset.customer.query;

import ma.enset.customer.domain.CustomerStatus;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Côté QUERY : sert les requêtes depuis la read model. Jamais l'agrégat directement.
 */
@Component
public class CustomerQueryHandler {

    private final CustomerRepository repository;

    public CustomerQueryHandler(CustomerRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public Optional<CustomerView> handle(FindCustomerById query) {
        return repository.findById(query.customerId());
    }

    @QueryHandler
    public List<CustomerView> handle(FindAllCustomers query) {
        return repository.findByStatusNot(CustomerStatus.DELETED);
    }

    @QueryHandler
    public Optional<CustomerView> handle(FindCustomerByEmail query) {
        return repository.findByEmailIgnoreCase(query.email());
    }
}
