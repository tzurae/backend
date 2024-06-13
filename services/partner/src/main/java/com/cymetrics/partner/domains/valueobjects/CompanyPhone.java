package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import javax.persistence.Embeddable;
import java.util.function.Predicate;

@Embeddable
public class CompanyPhone extends ValueObject<String> {

    private static final String PHONE_PATTERN = "^\\+?\\d{10,14}$";

    public CompanyPhone(String value) {
        super(value);
    }

    public CompanyPhone() {}

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(PHONE_PATTERN);
    }

    public String getValue() {
        return super.getValue();
    }

}
