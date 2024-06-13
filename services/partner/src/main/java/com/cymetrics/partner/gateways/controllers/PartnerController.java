package com.cymetrics.partner.gateways.controllers;

import com.cymetrics.partner.applications.PartnerAppService;
import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.gateways.controllers.dto.CreatePartnerDTO;
import com.cymetrics.sharedpojo.pojo.JSONResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/partner")
public class PartnerController {

    private final PartnerAppService partnerAppService;

    @Autowired
    public PartnerController(
        PartnerAppService partnerAppService
    ) {this.partnerAppService = partnerAppService;}

    @PostMapping
    public JSONResult<Void> create(
        @Valid @RequestBody CreatePartnerDTO request
    ) {
        Partner partner = request.toPartner();
        return partnerAppService.createPartner(partner);
    }

}
