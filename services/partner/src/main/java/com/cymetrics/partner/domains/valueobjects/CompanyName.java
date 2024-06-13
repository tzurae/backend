package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import java.util.Objects;
import java.util.function.Predicate;

public class CompanyName extends ValueObject<String> {

    protected CompanyName() {
        super();
    }

    public CompanyName(String value) {
        super(value);
    }

    @Override
    protected Predicate<String> validator() {
        return Objects::nonNull;
    }

}
