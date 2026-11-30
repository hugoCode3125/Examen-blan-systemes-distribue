package ma.enset.customer.query;

import ma.enset.customer.domain.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerView, String> {

    Optional<CustomerView> findByEmailIgnoreCase(String email);

    List<CustomerView> findByStatusNot(CustomerStatus status);
}
