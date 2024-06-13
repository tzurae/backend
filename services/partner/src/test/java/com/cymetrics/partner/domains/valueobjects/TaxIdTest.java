package com.cymetrics.partner.domains.valueobjects;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class TaxIdTest {

    @Test
    public void testValidTaxId() {
        String validTaxId = "123456";
        TaxId taxId = new TaxId(validTaxId);
        assertThat(taxId.getValue()).isEqualTo(validTaxId);
    }

    @Test
    public void testInvalidTaxIdTooShort() {
        String invalidTaxId = "12345";
        assertThatThrownBy(() -> new TaxId(invalidTaxId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid value");
    }

    @Test
    public void testInvalidTaxIdTooLong() {
        String invalidTaxId = "1234567890123456";
        assertThatThrownBy(() -> new TaxId(invalidTaxId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid value");
    }

    @Test
    public void testInvalidTaxIdWithLetters() {
        String invalidTaxId = "12345A";
        assertThatThrownBy(() -> new TaxId(invalidTaxId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid value");
    }

    @Test
    public void testNullTaxId() {
        assertThatThrownBy(() -> new TaxId(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid value");
    }

    @Test
    public void testEmptyTaxId() {
        String invalidTaxId = "";
        assertThatThrownBy(() -> new TaxId(invalidTaxId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid value");
    }

    @Test
    public void testValidTaxIdWithMaximumLength() {
        String validTaxId = "123456789012345";
        TaxId taxId = new TaxId(validTaxId);
        assertThat(taxId.getValue()).isEqualTo(validTaxId);
    }

}
