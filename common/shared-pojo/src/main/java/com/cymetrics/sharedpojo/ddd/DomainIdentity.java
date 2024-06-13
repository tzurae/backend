package com.cymetrics.sharedpojo.ddd;

import org.n3r.idworker.Sid;

import java.io.Serializable;

public abstract class DomainIdentity implements Identity<String>, RandomIdentity<String>, Serializable {

    private final String value;

    private final String domain;

    public DomainIdentity(String domain) {
        this.domain = domain;
        this.value = this.generateId(domain);
    }

    /**
     * if the initialization has domain and value input, then create the object directly without assigning id
     * usually the situation happen on turing the id from database into domain object
     */
    public DomainIdentity(
        String domain,
        String value
    ) {
        this.domain = domain;
        this.value = domain + "-" + value;
    }

    /**
     * turn the id that that having type of string into domain object
     */
    public static <T extends DomainIdentity> T fromString(
        String value,
        Class<T> clazz
    ) {
        try {
            String[] inputs = handleStringSplitToDomainAndKey(value);
            return clazz.getDeclaredConstructor(String.class, String.class).newInstance(inputs[0], inputs[1]);
        } catch (Exception e) {
            throw new IllegalArgumentException("Unable to create instance of " + clazz.getName(), e);
        }
    }

    private static String[] handleStringSplitToDomainAndKey(String value) {
        String[] parts = value.split("-", 2);
        if (value.isEmpty() || parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            throw new RuntimeException("Error: No delimiter found in the string");
        }
        return parts;
    }

    private String generateId(String domain) {
        return domain + "-" + Sid.nextShort();
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public String next() {
        return this.generateId(this.domain);
    }

}
