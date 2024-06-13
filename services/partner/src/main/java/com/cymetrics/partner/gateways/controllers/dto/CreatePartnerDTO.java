package com.cymetrics.partner.gateways.controllers.dto;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePartnerDTO {

    @NotNull(message = "Company name is required")
    @NotEmpty(message = "Company name cannot be empty")
    private String companyName;

    @Pattern(regexp = "^\\+?[0-9. ()-]{7,25}$", message = "Invalid phone number")
    private String companyPhone;

    private String contactLastName;

    private String contactFirstName;

    @Pattern(regexp = "^\\+?[0-9. ()-]{7,25}$", message = "Invalid phone number")
    private String contactMobile;

    @NotNull(message = "Email is required")
    @NotEmpty(message = "Email cannot be empty")
    @javax.validation.constraints.Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Platform permission is required")
    private PlatformPermissions platformPermission;

    @NotNull(message = "Country is required")
    @NotEmpty(message = "Country cannot be empty")
    private String country;

    @NotNull(message = "tax ID is required")
    @NotEmpty(message = "tax ID cannot be empty")
    private String taxId;

    private String city;

    @Pattern(regexp = "^[0-9]{5}(?:-[0-9]{4})?$", message = "Invalid postal code")
    private String postalCode;

    private String address1;

    private String address2;

    private String notes;

    public Partner toPartner() {
        return Partner.builder()
            .companyName(new CompanyName(companyName))
            .companyPhone(new CompanyPhone(companyPhone))
            .address(new Address(country, city, new ZipCode(postalCode), address1, address2))
            .taxId(new TaxId(taxId))
            .contactPersonInfo(new ContactPersonInfo(contactLastName, contactFirstName,
                                                     new CellPhone(contactMobile), new Email(email)
            ))
            .platformPermissions(platformPermission)
            .notes(notes)
            .build();
    }

}
