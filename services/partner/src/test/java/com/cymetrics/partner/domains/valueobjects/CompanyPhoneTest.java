package com.cymetrics.partner.domains.valueobjects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class CompanyPhoneTest {

    @Test
    public void shouldCreateCompanyPhoneWithValidPhoneNumber() {
        String validPhoneNumber = "+1234567890";
        CompanyPhone companyPhone = new CompanyPhone(validPhoneNumber);
        assertEquals(validPhoneNumber, companyPhone.getValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {"123", "1234567890123456", "invalid", "+123abc456"})
    void shouldThrowExceptionForInvalidPhoneNumber(String invalidPhoneNumber) {
        assertThrows(IllegalArgumentException.class, () -> new CompanyPhone(invalidPhoneNumber));
    }

    @Test
    public void shouldThrowExceptionForNullPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> new CompanyPhone(null));
    }

    @Test
    public void shouldBeEqualToAnotherCompanyPhoneWithTheSameValue() {
        String phoneNumber = "+1234567890";
        CompanyPhone companyPhone1 = new CompanyPhone(phoneNumber);
        CompanyPhone companyPhone2 = new CompanyPhone(phoneNumber);
        assertEquals(companyPhone1, companyPhone2);
    }

    @Test
    public void shouldNotBeEqualToAnotherCompanyPhoneWithADifferentValue() {
        CompanyPhone companyPhone1 = new CompanyPhone("+1234567890");
        CompanyPhone companyPhone2 = new CompanyPhone("+9876543210");
        assertNotEquals(companyPhone1, companyPhone2);
    }

}
