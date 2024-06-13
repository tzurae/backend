package com.cymetrics.partner.domains.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class EmailTest {

    @Test
    public void shouldCreateEmailWithValidEmailAddress() {
        String validEmail = "test@cymetrics.com";
        Email email = new Email(validEmail);
        assertEquals(validEmail, email.getValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid.email", "invalid@email", "@invalid.com", "invalid@.com"})
    @DisplayName("Should throw exception for invalid email address")
    void shouldThrowExceptionForInvalidEmailAddress(String invalidEmail) {
        assertThrows(IllegalArgumentException.class, () -> new Email(invalidEmail));
    }

    @Test
    public void shouldThrowExceptionForNullEmailAddress() {
        assertThrows(IllegalArgumentException.class, () -> new Email(null));
    }

    @Test
    public void shouldBeEqualToAnotherEmailWithTheSameValue() {
        String emailAddress = "test@example.cy";
        Email email1 = new Email(emailAddress);
        Email email2 = new Email(emailAddress);
        assertEquals(email1, email2);
    }

    @Test
    public void shouldNotBeEqualToAnotherEmailWithADifferentValue() {
        Email email1 = new Email("test1@cy.com");
        Email email2 = new Email("test2@cy.com");
        assertNotEquals(email1, email2);
    }

}
