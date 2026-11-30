package ma.enset.customer.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import ma.enset.customer.domain.Address;

public record CreateCustomerRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @Valid AddressRequest address
) {
    public Address toAddress() {
        return address == null ? null : address.toAddress();
    }
}
