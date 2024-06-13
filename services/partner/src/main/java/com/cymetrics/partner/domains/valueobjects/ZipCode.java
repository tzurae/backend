package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import javax.persistence.Embeddable;
import java.util.function.Predicate;

@Embeddable
public class ZipCode extends ValueObject<String> {

    private static final String ZIPCODE_PATTERN = "\\d{5}(?:[-\\s]\\d{4})?$";

    public ZipCode(String value) {
        super(value);
    }

    public ZipCode() {
    }

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(ZIPCODE_PATTERN);
    }

    public String getValue() {
        return super.getValue();
    }

}
