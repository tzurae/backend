package com.cymetrics.partner.domains;

import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;

public class PartnerFactory {

    public static Partner createPartner(
        PartnerId partnerId,
        CompanyName companyName,
        CompanyPhone companyPhone,
        Address address,
        TaxId taxId,
        ContactPersonInfo contactPersonInfo,
        PlatformPermissions platformPermissions,
        String notes
    ) {
        return new Partner(
            partnerId,
            companyName,
            companyPhone,
            address,
            taxId,
            contactPersonInfo,
            platformPermissions,
            notes
        );
    }

}
