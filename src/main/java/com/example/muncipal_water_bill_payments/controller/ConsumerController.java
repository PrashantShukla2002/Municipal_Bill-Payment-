package com.example.muncipal_water_bill_payments.controller;

import com.example.muncipal_water_bill_payments.entity.Consumer;
import com.example.muncipal_water_bill_payments.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/consumer")
@CrossOrigin("*")
public class ConsumerController {

    @Autowired
    private ConsumerService service;

    // Add Consumer
    @PostMapping("/add")
    public Consumer addConsumer(@RequestBody Consumer consumer) {
        return service.saveConsumer(consumer);
    }

    // Get All Consumers
    @GetMapping("/all")
    public List<Consumer> getAllConsumers() {
        return service.getAllConsumers();
    }

    // Get Consumer By Id
    @GetMapping("/id/{id}")
    public Optional<Consumer> getConsumerById(@PathVariable Long id) {
        return service.getConsumerById(id);
    }

    // Search Consumer By Mobile
    @GetMapping("/mobile/{mobile}")
    public Optional<Consumer> getConsumerByMobile(@PathVariable String mobile) {
        return service.getByMobile(mobile);
    }

    // Update Consumer
    @PutMapping("/update/{id}")
    public Consumer updateConsumer(@PathVariable Long id,
                                   @RequestBody Consumer consumer) {
        return service.updateConsumer(id, consumer);
    }

    // Delete Consumer
    @DeleteMapping("/delete/{id}")
    public String deleteConsumer(@PathVariable Long id) {
        service.deleteConsumer(id);
        return "Consumer Deleted Successfully";
    }

    // Pay Bill
    @PutMapping("/pay/{id}")
    public Consumer payBill(@PathVariable Long id) {
        return service.payBill(id);
    }

    // Create Payment Link
    @PutMapping("/link/{id}")
    public Consumer createPaymentLink(@PathVariable Long id) {
        return service.createPaymentLink(id);
    }

    // Get Pending Bills
    @GetMapping("/pending")
    public List<Consumer> getPendingBills() {
        return service.getPendingBills();
    }

    // Get Paid Bills
    @GetMapping("/paid")
    public List<Consumer> getPaidBills() {
        return service.getPaidBills();
    }

    // Get Total Revenue
    @GetMapping("/revenue")
    public Double getRevenue() {
        return service.getTotalRevenue();
    }

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {

        Map<String, Object> dashboard = new HashMap<>();

        dashboard.put("totalConsumers", service.getConsumerCount());
        dashboard.put("paidConsumers", service.getPaidCount());
        dashboard.put("pendingConsumers", service.getPendingCount());
        dashboard.put("totalRevenue", service.getTotalRevenue());

        return dashboard;
    }


    // Total Consumers Count
    @GetMapping("/count")
    public long getConsumerCount() {
        return service.getConsumerCount();
    }

    // Paid Consumers Count
    @GetMapping("/paid/count")
    public long getPaidCount() {
        return service.getPaidCount();
    }

    // Pending Consumers Count
    @GetMapping("/pending/count")
    public long getPendingCount() {
        return service.getPendingCount();
    }

    // Home API
    @GetMapping("/")
    public String home() {
        return "Municipal Water Bill Payment Application Running";
    }
}