package com.cymetrics.partner.gateways.persistences.entities;

import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "partner", schema = "partner")
public class PartnerEntity {

    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "company_phone")
    private String companyPhone;

    @Column(name = "address_country")
    private String country;

    @Column(name = "address_city")
    private String city;

    @Column(name = "address_zip_code")
    private String zipcode;

    @Column(name = "address_line1")
    private String address1;

    @Column(name = "address_line2")
    private String address2;

    @Column(name = "tax_id")
    private String taxId;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "cell_phone")
    private String cellPhone;

    @Column(name = "email")
    private String email;

    @Column(name = "platform_permissions")
    @Enumerated(EnumType.STRING)
    private PlatformPermissions platformPermissions;

    @Column(name = "notes")
    private String notes;

}
