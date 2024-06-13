package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.DomainIdentity;

import javax.persistence.Embeddable;
import java.io.Serial;

@Embeddable
public final class PartnerId extends DomainIdentity {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final String DOMAIN = "partner";

    public PartnerId() {
        super(DOMAIN);
    }

    public PartnerId(
        String domain,
        String value
    ) {
        super(DOMAIN, value);
    }

    public String getValue() {
        return value();
    }

}
