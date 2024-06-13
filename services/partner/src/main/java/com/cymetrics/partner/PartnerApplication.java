package com.cymetrics.partner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication()
@ComponentScan(
    basePackages = {
        "org.n3r.idworker",
        "com.cymetrics.partner",
        "com.cymetrics.webcomponents",
        "com.cymetrics.sharedpojo"
    }
)
@EnableDiscoveryClient
public class PartnerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PartnerApplication.class, args);
    }

}
