package com.cymetrics.partner.interfaces.persistences;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.PartnerId;
import com.cymetrics.partner.domains.valueobjects.TaxId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnerRepository extends JpaRepository<Partner, PartnerId> {

    boolean existsByTaxId(TaxId taxId);

}
