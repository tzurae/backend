package com.cymetrics.partner.domains.valueobjects;

import lombok.Getter;

@Getter
public class Address {

    final String country;

    final String city;

    final ZipCode zipCode;

    final String address1;

    final String address2;

    public Address(
        String country,
        String city,
        ZipCode zipCode,
        String address1,
        String address2
    ) {
        this.country = country;
        this.city = city;
        this.zipCode = zipCode;
        this.address1 = address1;
        this.address2 = address2;
    }

}
