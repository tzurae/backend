package com.cymetrics.partner.gateways.persistences.repository;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.TaxId;
import com.cymetrics.partner.gateways.persistences.entities.PartnerEntity;
import com.cymetrics.partner.gateways.persistences.mappers.PartnerMapper;
import com.cymetrics.partner.gateways.persistences.repository.jpa.JpaPartnerRepository;
import com.cymetrics.partner.interfaces.persistences.PartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PartnerRepositoryImpl implements PartnerRepository {

    private final JpaPartnerRepository jpaRepository;

    @Autowired
    public PartnerRepositoryImpl(JpaPartnerRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByTaxId(TaxId taxId) {
        return jpaRepository.existsByTaxId(taxId.getValue());
    }

    @Override
    public void save(Partner partner) {
        PartnerEntity partnerEntity = PartnerMapper.toEntity(partner);
        this.jpaRepository.save(partnerEntity);
    }

}
