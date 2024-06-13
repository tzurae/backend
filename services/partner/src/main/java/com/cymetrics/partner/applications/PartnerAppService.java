package com.cymetrics.partner.applications;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.exceptions.PartnerCreationException;
import com.cymetrics.partner.domains.services.CreatePartnerService;
import com.cymetrics.sharedpojo.enums.StatusCode;
import com.cymetrics.sharedpojo.pojo.JSONResult;
import com.cymetrics.webcomponents.exception.ResourceAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
public class PartnerAppService {

    static Logger logger = LoggerFactory.getLogger(PartnerAppService.class);

    private final CreatePartnerService createPartnerService;

    @Autowired
    public PartnerAppService(
        CreatePartnerService createPartnerService
    ) {this.createPartnerService = createPartnerService;}

    @Transactional
    public JSONResult<Void> createPartner(Partner partner) {
        try {
            createPartnerService.execute(partner);
            return JSONResult.ok();
        } catch (PartnerCreationException e) {
            logger.error("[CreatePartner][DataAccessException] " +
                             "ErrorMessage: {},  CompanyName: {}, Exception: {}",
                         e.getMessage(), partner.provideCompanyName(), e
            );
            return JSONResult.error(StatusCode.INTERNAL_SERVER_ERROR, e.getMessage());
        } catch (ResourceAlreadyExistsException e) {
            logger.error("[CreatePartner][ResourceAlreadyExistsException] " +
                             "ErrorMessage: {},  TaxID: {} , CompanyName: {}, Exception: {}",
                         e.getMessage(), partner.provideTaxInfoForVerification(), partner.provideCompanyName(), e
            );
            return JSONResult.error(StatusCode.CONFLICT, e.getMessage());
        }
    }

}
