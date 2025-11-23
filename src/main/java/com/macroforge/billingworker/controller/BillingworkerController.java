package com.macroforge.billingworker.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.billingworker.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class BillingworkerController {
    private final CoreapiClient coreapiClient;
    public BillingworkerController(String unusedParam, CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getBillingworker(String unusedParam, @PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
