package com.cymetrics.partner.domains.valueobjects;

import lombok.Getter;

@Getter
public class ContactPersonInfo {

    final String lastName;

    final String firstName;

    final CellPhone cellPhone;

    final Email email;

    public ContactPersonInfo(
        String lastName,
        String firstName,
        CellPhone cellPhone,
        Email email
    ) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.cellPhone = cellPhone;
        this.email = email;
    }

}
