package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import java.util.function.Predicate;

public class Email extends ValueObject<String> {

    private static final String EMAIL_PATTERN = "^\\S+@\\S+\\.\\S+$";

    protected Email(String value) {
        super(value);
    }

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(EMAIL_PATTERN);
    }

}
