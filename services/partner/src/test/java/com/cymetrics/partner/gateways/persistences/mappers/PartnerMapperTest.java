package com.cymetrics.partner.gateways.persistences.mappers;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.PartnerFactory;
import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.partner.gateways.persistences.entities.PartnerEntity;
import com.cymetrics.sharedpojo.enums.PlatformPermissions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PartnerMapperTest {

    @Test
    void testToEntity() {
        Partner partner = PartnerFactory.createPartner(
            new PartnerId(),
            new CompanyName("Test Company"),
            new CompanyPhone("1234567890"),
            new Address("US", "New York", new ZipCode("10001"), "123 Main St", "Apt 4B"),
            new TaxId("123456"),
            new ContactPersonInfo("John", "Doe",
                                  new CellPhone("+886970878878"), new Email("john.doe@example.com")
            ),
            PlatformPermissions.EAS,
            "Test notes"
        );
        PartnerEntity entity = PartnerMapper.toEntity(partner);
        assertTrue(entity.getId().startsWith("partner-"));
        assertEquals("Test Company", entity.getCompanyName());
        assertEquals("1234567890", entity.getCompanyPhone());
        assertEquals("US", entity.getCountry());
        assertEquals("New York", entity.getCity());
        assertEquals("10001", entity.getZipcode());
        assertEquals("123 Main St", entity.getAddress1());
        assertEquals("Apt 4B", entity.getAddress2());
        assertEquals("123456", entity.getTaxId());
        assertEquals("John", entity.getLastName());
        assertEquals("Doe", entity.getFirstName());
        assertEquals("+886970878878", entity.getCellPhone());
        assertEquals("john.doe@example.com", entity.getEmail());
        assertEquals(PlatformPermissions.EAS, entity.getPlatformPermissions());
        assertEquals("Test notes", entity.getNotes());
    }

    @Test
    void testToDomain() {
        PartnerEntity entity = PartnerEntity.builder()
            .id("partner-CYISBEST")
            .companyName("companyName")
            .companyPhone("+886978878878")
            .country("country")
            .city("city")
            .zipcode("10001")
            .address1("address1")
            .address2("address2")
            .taxId("100011")
            .lastName("lastName")
            .firstName("firstName")
            .cellPhone("886970878878")
            .email("john.doe@example.com")
            .platformPermissions(PlatformPermissions.EAS)
            .notes("notes")
            .build();
        Partner partner = PartnerMapper.toDomain(entity);
        assertNotNull(partner);
        assertEquals("partner-CYISBEST", partner.getPartnerId().value());
        assertEquals("companyName", partner.getCompanyName().getValue());
        assertEquals("+886978878878", partner.getCompanyPhone().getValue());
        assertEquals("country", partner.getAddress().getCountry());
        assertEquals("city", partner.getAddress().getCity());
        assertEquals("10001", partner.getAddress().getZipCode().getValue());
        assertEquals("address1", partner.getAddress().getAddress1());
        assertEquals("address2", partner.getAddress().getAddress2());
        assertEquals("100011", partner.getTaxId().getValue());
        assertEquals("lastName", partner.getContactPersonInfo().getLastName());
        assertEquals("firstName", partner.getContactPersonInfo().getFirstName());
        assertEquals("886970878878", partner.getContactPersonInfo().getCellPhone().getValue());
        assertEquals("john.doe@example.com", partner.getContactPersonInfo().getEmail().getValue());
        assertEquals(PlatformPermissions.EAS, partner.getPlatformPermissions());
        assertEquals("notes", partner.getNotes());
    }

    @Test
    public void testToEntityWithNullPartnerId() {
        Partner partner = PartnerFactory.createPartner(
            null,
            new CompanyName("Test Company"),
            new CompanyPhone("1234567890"),
            new Address("US", "New York", new ZipCode("10001"), "123 Main St", "Apt 4B"),
            new TaxId("123456"),
            new ContactPersonInfo("John", "Doe",
                                  new CellPhone("+886970878878"), new Email("john.doe@example.com")
            ),
            PlatformPermissions.EAS,
            "Test notes"
        );
        assertThrows(NullPointerException.class, () -> {
            PartnerMapper.toEntity(partner);
        }, "PartnerId cannot be null");
    }

}
