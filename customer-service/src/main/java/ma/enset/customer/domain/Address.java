package ma.enset.customer.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

/**
 * Value Object : adresse d'un client.
 */
@Embeddable
public class Address implements Serializable {

    @Column(name = "address_street")
    private String street;

    @Column(name = "address_city")
    private String city;

    @Column(name = "address_postal_code")
    private String postalCode;

    @Column(name = "address_country")
    private String country;

    protected Address() {
        // constructeur JPA
    }

    public Address(String street, String city, String postalCode, String country) {
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Address other)) return false;
        return java.util.Objects.equals(street, other.street)
                && java.util.Objects.equals(city, other.city)
                && java.util.Objects.equals(postalCode, other.postalCode)
                && java.util.Objects.equals(country, other.country);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(street, city, postalCode, country);
    }

    @Override
    public String toString() {
        return "Address{street='" + street + "', city='" + city
                + "', postalCode='" + postalCode + "', country='" + country + "'}";
    }
}
