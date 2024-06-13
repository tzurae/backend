package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import java.util.function.Predicate;

public class CellPhone extends ValueObject<String> {

    private static final String PHONE_PATTERN = "^\\+?[0-9. ()-]{7,25}%";

    public CellPhone(String value) {
        super(value);
    }

    public String getValue() {
        return super.getValue();
    }

    @Override
    protected Predicate<String> validator() {
        return value -> value != null;
    }

}
