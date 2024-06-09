package com.cymetrics.partner.domains.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ZipCodeTest {

    @Test
    void testValidZipCode() {
        String validZipCode = "12345";
        ZipCode zipCode = new ZipCode(validZipCode);
        assertEquals(zipCode.getValue(), validZipCode);
    }

    @Test
    void testValidZipWith4Code() {
        String validZipCode = "12345-1234";
        ZipCode zipCode = new ZipCode(validZipCode);
        assertEquals(zipCode.getValue(), validZipCode);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1234", "123456", "12345-", "12345-678", "abcde"})
    @DisplayName("Invalid zipcodes should throw IllegalArgumentException")
    void testInValid(String invalidCodes) {
        assertThrows(IllegalArgumentException.class, () -> new ZipCode(invalidCodes));
    }

    @Test
    void testEquality() {
        ZipCode z1 = new ZipCode("12345");
        ZipCode z2 = new ZipCode("12345");
        assertEquals(z1, z2);
    }

}
