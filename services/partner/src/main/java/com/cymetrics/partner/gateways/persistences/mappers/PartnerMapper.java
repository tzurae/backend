package com.cymetrics.partner.gateways.persistences.mappers;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.PartnerFactory;
import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.partner.gateways.persistences.entities.PartnerEntity;

public class PartnerMapper {

    public static PartnerEntity toEntity(Partner partner) {
        if (partner == null) {
            return null;
        }
        return PartnerEntity.builder()
            .id(partner.getPartnerId().value())
            .companyName(partner.getCompanyName().getValue())
            .companyPhone(partner.getCompanyPhone().getValue())
            .country(partner.getAddress().getCountry())
            .city(partner.getAddress().getCity())
            .zipcode(partner.getAddress().getZipCode().getValue())
            .address1(partner.getAddress().getAddress1())
            .address2(partner.getAddress().getAddress2())
            .taxId(partner.getTaxId().getValue())
            .lastName(partner.getContactPersonInfo().getLastName())
            .firstName(partner.getContactPersonInfo().getFirstName())
            .cellPhone(partner.getContactPersonInfo().getCellPhone().getValue())
            .email(partner.getContactPersonInfo().getEmail().getValue())
            .platformPermissions(partner.getPlatformPermissions())
            .notes(partner.getNotes())
            .build();
    }

    public static Partner toDomain(PartnerEntity entity) {
        if (entity == null) {
            return null;
        }
        return PartnerFactory.createPartner(
            PartnerId.fromString(entity.getId(), PartnerId.class),
            new CompanyName(entity.getCompanyName()),
            new CompanyPhone(entity.getCompanyPhone()),
            new Address(
                entity.getCountry(),
                entity.getCity(),
                new ZipCode(entity.getZipcode()),
                entity.getAddress1(),
                entity.getAddress2()
            ),
            new TaxId(entity.getTaxId()),
            new ContactPersonInfo(
                entity.getLastName(),
                entity.getFirstName(),
                new CellPhone(entity.getCellPhone()),
                new Email(entity.getEmail())
            ),
            entity.getPlatformPermissions(),
            entity.getNotes()
        );
    }

}
