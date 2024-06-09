package com.cymetrics.sharedpojo.ddd;

import org.n3r.idworker.Sid;

public abstract class DomainIdentity implements Identity<String>, RandomIdentity<String> {

    private final String value;

    private final String domain;

    public DomainIdentity(String domain) {
        this.domain = domain;
        this.value = this.generateId(domain);
    }

    private String generateId(String domain) {
        return domain + "-" + Sid.nextShort();
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public boolean isEmpty() {
        return value.isEmpty();
    }

    @Override
    public String emptyId() {
        return "";
    }

    @Override
    public String next() {
        return this.generateId(this.domain);
    }

}
