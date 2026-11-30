package ma.enset.customer.rest;

import ma.enset.customer.query.CustomerView;
import ma.enset.customer.query.FindAllCustomers;
import ma.enset.customer.query.FindCustomerByEmail;
import ma.enset.customer.query.FindCustomerById;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * Côté QUERY REST : lit la projection read model via QueryGateway (CQRS).
 */
@RestController
@RequestMapping("/customers")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public List<CustomerView> findAll() {
        return queryGateway.query(new FindAllCustomers(), ResponseTypes.multipleInstancesOf(CustomerView.class))
                .join();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerView> findById(@PathVariable String customerId) {
        Optional<CustomerView> view = queryGateway.query(
                        new FindCustomerById(customerId),
                        ResponseTypes.optionalInstanceOf(CustomerView.class))
                .join();
        return view.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-email")
    public ResponseEntity<CustomerView> findByEmail(@RequestParam String email) {
        Optional<CustomerView> view = queryGateway.query(
                        new FindCustomerByEmail(email),
                        ResponseTypes.optionalInstanceOf(CustomerView.class))
                .join();
        return view.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
