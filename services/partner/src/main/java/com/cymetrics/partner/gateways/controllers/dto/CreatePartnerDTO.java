package com.cymetrics.partner.gateways.controllers.dto;

import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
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
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Platform permission is required")
    private PlatformPermissions platformPermission;

    @NotNull(message = "Country/Region is required")
    @NotEmpty(message = "Country/Region cannot be empty")
    private String countryRegion;

    @NotNull(message = "Company ID is required")
    @NotEmpty(message = "Company ID cannot be empty")
    private String companyId;

    private String city;

    @Pattern(regexp = "^[0-9]{5}(?:-[0-9]{4})?$", message = "Invalid postal code")
    private String postalCode;

    private String address;

    private String notes;

}
