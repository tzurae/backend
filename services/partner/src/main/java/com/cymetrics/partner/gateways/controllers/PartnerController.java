package com.cymetrics.partner.gateways.controllers;

import com.cymetrics.partner.gateways.controllers.dto.CreatePartnerDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/partner")
public class PartnerController {

    @PostMapping
    public String create(
        @Valid @RequestBody CreatePartnerDTO request
    ) {
        return "hello world";
    }

}
