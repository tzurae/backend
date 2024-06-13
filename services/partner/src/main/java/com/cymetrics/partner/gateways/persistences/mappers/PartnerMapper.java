package com.cymetrics.partner.gateways.persistences.mappers;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.*;
import com.cymetrics.partner.gateways.persistences.entities.PartnerEntity;

public class PartnerMapper {

    public static PartnerEntity toEntity(Partner partner) {
        if (partner == null) {
            return null;
        }
        return PartnerEntity.builder()
            .id(partner.getPartnerId().getValue())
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
        return Partner.builder()
            .partnerId(PartnerId.fromString(entity.getId(), PartnerId.class))
            .companyName(new CompanyName(entity.getCompanyName()))
            .companyPhone(new CompanyPhone(entity.getCompanyPhone()))
            .address(new Address(
                entity.getCountry(),
                entity.getCity(),
                new ZipCode(entity.getZipcode()),
                entity.getAddress1(),
                entity.getAddress2()
            ))
            .taxId(new TaxId(entity.getTaxId()))
            .contactPersonInfo(new ContactPersonInfo(
                entity.getLastName(),
                entity.getFirstName(),
                new CellPhone(entity.getCellPhone()),
                new Email(entity.getEmail())
            ))
            .platformPermissions(entity.getPlatformPermissions())
            .notes(entity.getNotes())
            .build();
    }

}
