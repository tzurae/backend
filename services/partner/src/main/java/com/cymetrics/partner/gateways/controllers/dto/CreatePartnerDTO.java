package com.cymetrics.partner.gateways.controllers.dto;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.PartnerFactory;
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

    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "contactLastName must contain non-alphabetic characters")
    private String contactLastName;

    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "contactFirstName must contain non-alphabetic characters")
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
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "city name must not contain alphabetic characters")
    private String country;

    @NotNull(message = "tax ID is required")
    @NotEmpty(message = "tax ID cannot be empty")
    @Pattern(regexp = "^\\d{6,15}$", message = "taxId must only contain alphabetic characters")
    private String taxId;

    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "city name must not contain alphabetic characters")
    private String city;

    @Pattern(regexp = "^[0-9]{5}(?:-[0-9]{4})?$", message = "Invalid postal code")
    private String postalCode;

    private String address1;

    private String address2;

    private String notes;

    public Partner toPartner() {
        return PartnerFactory.createPartner(
            new PartnerId(),
            new CompanyName(companyName),
            new CompanyPhone(companyPhone),
            new Address(country, city, new ZipCode(postalCode), address1, address2),
            new TaxId(taxId),
            new ContactPersonInfo(contactLastName, contactFirstName,
                                  new CellPhone(contactMobile), new Email(email)
            ),
            platformPermission,
            notes
        );
    }

}
