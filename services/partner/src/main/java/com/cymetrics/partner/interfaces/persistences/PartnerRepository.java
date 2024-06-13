package com.cymetrics.partner.interfaces.persistences;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.valueobjects.TaxId;

public interface PartnerRepository {

    boolean existsByTaxId(TaxId taxId);

    void save(Partner partner);

}
