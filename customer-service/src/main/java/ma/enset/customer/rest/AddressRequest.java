package ma.enset.customer.rest;

import ma.enset.customer.domain.Address;

public record AddressRequest(
        String street,
        String city,
        String postalCode,
        String country
) {
    public Address toAddress() {
        return new Address(street, city, postalCode, country);
    }
}
