package com.cymetrics.partner.gateways.persistences.repository.jpa;

import com.cymetrics.partner.gateways.persistences.entities.PartnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaPartnerRepository extends JpaRepository<PartnerEntity, String> {

    boolean existsByTaxId(String taxId);

}
