package com.cymetrics.partner.domains;

import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.sharedpojo.ddd.AggregateRoot;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;

public class Partner extends AggregateRoot<PartnerId> {

    private CompanyName companyName;

    private CompanyPhone companyPhone;

    private Address address;

    private ContactPersonInfo contactPersonInfo;

    private PlatformPermissions platformPermissions;

    private String notes;

}
