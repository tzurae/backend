package com.cymetrics.partner.gateways.factories;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;

public class PartnerFactory {

    public static Partner createPartner(
        CompanyName companyName,
        CompanyPhone companyPhone,
        Address address,
        TaxId taxId,
        ContactPersonInfo contactPersonInfo,
        PlatformPermissions platformPermissions,
        String notes
    ) {
        return new Partner(
        );
    }

}
