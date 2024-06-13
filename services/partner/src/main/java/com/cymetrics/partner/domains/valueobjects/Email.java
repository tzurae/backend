package com.cymetrics.partner.domains.valueobjects;

import com.cymetrics.sharedpojo.ddd.ValueObject;

import javax.persistence.Embeddable;
import java.util.function.Predicate;

@Embeddable
public class Email extends ValueObject<String> {

    private static final String EMAIL_PATTERN = "^\\S+@\\S+\\.\\S+$";

    public Email(String value) {
        super(value);
    }

    public Email() {}

    @Override
    protected Predicate<String> validator() {
        return value -> value != null && value.matches(EMAIL_PATTERN);
    }

    public String getValue() {
        return super.getValue();
    }

}
