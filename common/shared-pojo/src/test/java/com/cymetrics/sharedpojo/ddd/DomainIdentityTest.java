package com.cymetrics.sharedpojo.ddd;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class DomainIdentityTest {

    private static Method handleStringSplitToDomainAndKeyMethod;

    @BeforeAll
    public static void setup() throws Exception {
        handleStringSplitToDomainAndKeyMethod = DomainIdentity.class.getDeclaredMethod("handleStringSplitToDomainAndKey", String.class);
        handleStringSplitToDomainAndKeyMethod.setAccessible(true);
    }

    private String[] invokeHandleStringSplitToDomainAndKey(String value) throws Exception {
        return (String[]) handleStringSplitToDomainAndKeyMethod.invoke(null, value);
    }

    private void assertThrowsRuntimeException(
        String value,
        String expectedMessage
    ) {
        Exception exception = assertThrows(Exception.class, () -> {
            invokeHandleStringSplitToDomainAndKey(value);
        });
        assertTrue(exception.getCause() instanceof RuntimeException);
        assertEquals(expectedMessage, exception.getCause().getMessage());
    }

    @Test
    public void testHandleStringSplitToDomainAndKey_InvalidInput() {
        String value = "INVALIDFORMAT";
        assertThrowsRuntimeException(value, "Error: No delimiter found in the string");
    }

    @Test
    public void testHandleStringSplitToDomainAndKey_EmptyInput() {
        String value = "";
        assertThrowsRuntimeException(value, "Error: No delimiter found in the string");
    }

    @Test
    public void testHandleStringSplitToDomainAndKey_NoKey() {
        String value = "TEST-";
        assertThrowsRuntimeException(value, "Error: No delimiter found in the string");
    }

    @Test
    public void testHandleStringSplitToDomainAndKey_NoDomain() {
        String value = "-ABC1234";
        assertThrowsRuntimeException(value, "Error: No delimiter found in the string");
    }

    @Test
    void testGenerateId() {
        TestDI testDI = new TestDI("TEST");
        assertNotNull(testDI.value());
        assertTrue(testDI.value().startsWith("TEST-"));
    }

    @Test
    void testFromString() {
        String id = "TEST-ABC1234";
        TestDI domainID = DomainIdentity.fromString(id, TestDI.class);
        assertNotNull(domainID);
        assertEquals(id, domainID.value());
    }

    @Test
    public void testHandleStringSplitToDomainAndKey_ValidInput() throws Exception {
        String value = "TEST-ABC1234";
        String[] parts = invokeHandleStringSplitToDomainAndKey(value);
        assertNotNull(parts);
        assertEquals(2, parts.length);
        assertEquals("TEST", parts[0]);
        assertEquals("ABC1234", parts[1]);
    }

    @Test
    public void testNext() {
        TestDI domainIdentity = new TestDI("TEST");
        String nextId = domainIdentity.next();
        assertNotNull(nextId);
        assertTrue(nextId.startsWith("TEST-"));
        assertNotEquals(domainIdentity.value(), nextId);
    }

    private static class TestDI extends DomainIdentity {

        public TestDI(String domain) {
            super(domain);
        }

        public TestDI(
            String domain,
            String value
        ) {
            super(domain, value);
        }

    }

}
