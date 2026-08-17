package com.example.muncipal_water_bill_payments.controller;

import com.example.muncipal_water_bill_payments.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cashfree")
public class CashfreeWebhookController {

    @Autowired
    private ConsumerService service;

    @PostMapping("/webhook/{id}")
    public ResponseEntity<String> webhook(@PathVariable Long id,
                                          @RequestBody String payload) {

        System.out.println("Webhook Received");
        System.out.println(payload);

        service.updatePaymentStatus(id);

        return ResponseEntity.ok("Payment Updated Successfully");
    }
}