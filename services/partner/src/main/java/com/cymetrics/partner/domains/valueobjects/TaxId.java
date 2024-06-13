package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import java.util.function.Predicate;

public class TaxId extends ValueObject<String> {

    private static final String TAX_ID_PATTERN = "^\\d{6,15}$";

    public TaxId(String value) {
        super(value);
    }

    public TaxId() {
    }

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(TAX_ID_PATTERN);
    }

}
