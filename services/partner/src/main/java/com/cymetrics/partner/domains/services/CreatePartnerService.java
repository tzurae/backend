package com.cymetrics.partner.domains.services;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.exceptions.PartnerCreationException;
import com.cymetrics.partner.interfaces.persistences.PartnerRepository;
import com.cymetrics.webcomponents.exception.ResourceAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
public class CreatePartnerService {

    private final PartnerRepository partnerRepository;

    @Autowired
    public CreatePartnerService(PartnerRepository partnerRepository) {this.partnerRepository = partnerRepository;}

    public void execute(Partner partner) {
        if (partnerRepository.existsByTaxId(partner.provideTaxInfoForVerification())) {
            throw new ResourceAlreadyExistsException(
                "Partner already exists with taxId: " + partner.provideTaxInfoForVerification());
        }
        try {
            partnerRepository.save(partner);
        } catch (DataAccessException e) {
            throw new PartnerCreationException("Failed to create partner", e);
        }
    }

}
