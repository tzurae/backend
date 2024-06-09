package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import java.util.function.Predicate;

public class ZipCode extends ValueObject<String> {

    private static final String ZIPCODE_PATTERN = "\\d{5}(?:[-\\s]\\d{4})?$";

    protected ZipCode(String value) {
        super(value);
    }

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(ZIPCODE_PATTERN);
    }

}
