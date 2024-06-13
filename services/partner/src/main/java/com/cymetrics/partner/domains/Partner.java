package com.cymetrics.partner.domains;

import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.ddd.AggregateRoot;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Partner extends AggregateRoot<PartnerId> {

    private final PartnerId partnerId;

    private final CompanyName companyName;

    private final CompanyPhone companyPhone;

    private final Address address;

    private final TaxId taxId;

    private final ContactPersonInfo contactPersonInfo;

    private final PlatformPermissions platformPermissions;

    private final String notes;

    public TaxId provideTaxInfoForVerification() {
        return taxId;
    }

    public CompanyName provideCompanyName() {
        return companyName;
    }

}
