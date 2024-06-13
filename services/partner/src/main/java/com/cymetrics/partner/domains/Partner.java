package com.cymetrics.partner.domains;

import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.ddd.AggregateRoot;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class Partner extends AggregateRoot<PartnerId> {

    private PartnerId partnerId;

    private CompanyName companyName;

    private CompanyPhone companyPhone;

    private Address address;

    private TaxId taxId;

    private ContactPersonInfo contactPersonInfo;

    private PlatformPermissions platformPermissions;

    private String notes;

    public TaxId provideTaxInfoForVerification() {
        return taxId;
    }

    public CompanyName provideCompanyName() {
        return companyName;
    }

}
