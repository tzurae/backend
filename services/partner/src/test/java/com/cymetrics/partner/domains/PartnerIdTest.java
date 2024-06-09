package com.cymetrics.partner.domains;

import com.cymetrics.partner.domains.valueobjects.PartnerId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PartnerIdTest {

    @Test
    void testConstructor() {
        PartnerId id = new PartnerId();
        assertNotNull(id);
        assertNotNull(id.value());
        assertTrue(id.value().startsWith("partner-"));
    }

    @Test
    void testNotEquals() {
        PartnerId partnerId1 = new PartnerId();
        PartnerId partnerId2 = new PartnerId();
        assertNotEquals(partnerId1, partnerId2);
    }

}
