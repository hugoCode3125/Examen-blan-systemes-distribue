package ma.enset.customer.rest;

import jakarta.validation.Valid;
import ma.enset.customer.command.ChangeCustomerAddress;
import ma.enset.customer.command.CreateCustomer;
import ma.enset.customer.command.DeactivateCustomer;
import ma.enset.customer.command.DeleteCustomer;
import ma.enset.customer.command.ReactivateCustomer;
import ma.enset.customer.command.UpdateCustomerDetails;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Côté COMMAND REST : envoie des commandes via CommandGateway.
 */
@RestController
@RequestMapping("/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> create(@Valid @RequestBody CreateCustomerRequest request) {
        String customerId = UUID.randomUUID().toString();
        return commandGateway.send(new CreateCustomer(
                        customerId,
                        request.name(),
                        request.email(),
                        request.toAddress()))
                .thenApply(v -> ResponseEntity.status(HttpStatus.CREATED).body(customerId));
    }

    @PutMapping("/{customerId}")
    public CompletableFuture<ResponseEntity<Void>> updateDetails(
            @PathVariable String customerId,
            @Valid @RequestBody UpdateCustomerRequest request) {
        return commandGateway.send(new UpdateCustomerDetails(customerId, request.name(), request.email()))
                .thenApply(v -> ResponseEntity.noContent().build());
    }

    @PutMapping("/{customerId}/address")
    public CompletableFuture<ResponseEntity<Void>> changeAddress(
            @PathVariable String customerId,
            @Valid @RequestBody AddressRequest request) {
        return commandGateway.send(new ChangeCustomerAddress(customerId, request.toAddress()))
                .thenApply(v -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{customerId}/deactivate")
    public CompletableFuture<ResponseEntity<Void>> deactivate(@PathVariable String customerId) {
        return commandGateway.send(new DeactivateCustomer(customerId))
                .thenApply(v -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{customerId}/reactivate")
    public CompletableFuture<ResponseEntity<Void>> reactivate(@PathVariable String customerId) {
        return commandGateway.send(new ReactivateCustomer(customerId))
                .thenApply(v -> ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{customerId}")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable String customerId) {
        return commandGateway.send(new DeleteCustomer(customerId))
                .thenApply(v -> ResponseEntity.noContent().build());
    }
}
