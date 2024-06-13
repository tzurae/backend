package com.cymetrics.partner.domains.exceptions;

public class PartnerCreationException extends RuntimeException {

    public PartnerCreationException(
        String message,
        Throwable cause
    ) {
        super(message, cause);
    }

}
