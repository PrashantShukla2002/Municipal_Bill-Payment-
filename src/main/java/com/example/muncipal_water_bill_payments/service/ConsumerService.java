package com.example.muncipal_water_bill_payments.service;

import com.example.muncipal_water_bill_payments.entity.Consumer;
import com.example.muncipal_water_bill_payments.repository.ConsumerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ConsumerService {

    @Autowired
    private ConsumerRepository repository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private CashfreeService cashfreeService;

    // ==========================
    // Save Consumer
    // ==========================
    public Consumer saveConsumer(Consumer consumer) {

        double totalBill = consumer.getUnitsConsumed() * consumer.getRatePerUnit();
        consumer.setTotalBill(totalBill);

        if (consumer.getBillStatus() == null) {
            consumer.setBillStatus("CREATED");
        }

        if (consumer.getPaymentStatus() == null) {
            consumer.setPaymentStatus("UNPAID");
        }

        return repository.save(consumer);
    }

    // ==========================
    // Get All Consumers
    // ==========================
    public List<Consumer> getAllConsumers() {
        return repository.findAll();
    }

    // ==========================
    // Get Consumer By Id
    // ==========================
    public Optional<Consumer> getConsumerById(Long id) {
        return repository.findById(id);
    }

    // ==========================
    // Search Consumer By Mobile
    // ==========================
    public Optional<Consumer> getByMobile(String mobile) {
        return repository.findByMobile(mobile);
    }

    // ==========================
    // Update Consumer
    // ==========================
    public Consumer updateConsumer(Long id, Consumer consumer) {

        Consumer existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setName(consumer.getName());
            existing.setEmail(consumer.getEmail());
            existing.setMobile(consumer.getMobile());
            existing.setAddress(consumer.getAddress());
            existing.setUnitsConsumed(consumer.getUnitsConsumed());
            existing.setRatePerUnit(consumer.getRatePerUnit());

            existing.setTotalBill(
                    consumer.getUnitsConsumed() *
                            consumer.getRatePerUnit());

            return repository.save(existing);
        }

        return null;
    }

    // ==========================
    // Delete Consumer
    // ==========================
    public void deleteConsumer(Long id) {
        repository.deleteById(id);
    }

    // ==========================
    // Generate Cashfree Payment Link
    // ==========================
    public Consumer createPaymentLink(Long id) {

        Consumer consumer = repository.findById(id).orElse(null);

        if (consumer != null) {

            String orderId =
                    "ORDER_" +
                            consumer.getId() +
                            "_" +
                            System.currentTimeMillis();

            String paymentLink =
                    cashfreeService.createPaymentLink(
                            orderId,
                            consumer.getTotalBill(),
                            consumer.getName(),
                            consumer.getEmail(),
                            consumer.getMobile()
                    );

            consumer.setPaymentLink(paymentLink);
            consumer.setBillStatus("LINK_SENT");

            repository.save(consumer);

            String subject = "Municipal Water Bill Payment";

            String body =
                    "Hello " + consumer.getName()
                            + "\n\nYour Municipal Water Bill is ready."
                            + "\n\nBill Amount : ₹" + consumer.getTotalBill()
                            + "\n\nClick the link below to pay your bill:\n\n"
                            + paymentLink
                            + "\n\nThank You,"
                            + "\nMunicipal Water Department";

            emailService.sendEmail(
                    consumer.getEmail(),
                    subject,
                    body
            );

            return consumer;
        }

        return null;
    }

    // ==========================
    // Pay Bill
    // ==========================
    public Consumer payBill(Long id) {

        Consumer consumer = repository.findById(id).orElse(null);

        if (consumer != null) {

            consumer.setPaymentStatus("PAID");
            consumer.setBillStatus("PAID");
            consumer.setPaymentDate(LocalDate.now());

            String subject = "Water Bill Payment Receipt";

            String body =
                    "Hello " + consumer.getName()
                            + "\n\nYour Water Bill Payment was Successful."
                            + "\n\nConsumer ID : " + consumer.getId()
                            + "\nAmount : ₹" + consumer.getTotalBill()
                            + "\nPayment Date : " + consumer.getPaymentDate()
                            + "\nStatus : " + consumer.getPaymentStatus()
                            + "\n\nThank You.";

            emailService.sendEmail(
                    consumer.getEmail(),
                    subject,
                    body
            );

            return repository.save(consumer);
        }

        return null;
    }

    // ==========================
    // Pending Bills
    // ==========================
    public List<Consumer> getPendingBills() {

        return repository.findByPaymentStatus("UNPAID");
    }

    // ==========================
    // Paid Bills
    // ==========================
    public List<Consumer> getPaidBills() {

        return repository.findByPaymentStatus("PAID");
    }

    // ==========================
    // Total Revenue
    // ==========================
    public Double getTotalRevenue() {

        return repository.findAll()
                .stream()
                .filter(c -> "PAID".equals(c.getPaymentStatus()))
                .mapToDouble(Consumer::getTotalBill)
                .sum();
    }

    // ==========================
    // Update Payment From Webhook
    // ==========================
    public Consumer updatePaymentStatus(Long id) {

        Consumer consumer = repository.findById(id).orElse(null);

        if (consumer != null) {

            consumer.setPaymentStatus("PAID");
            consumer.setBillStatus("PAID");
            consumer.setPaymentDate(LocalDate.now());

            return repository.save(consumer);
        }

        return null;
    }
    // Total Consumers
    public long getConsumerCount() {
        return repository.count();
    }



    // Paid Consumers Count
    public long getPaidCount() {
        return repository.countByPaymentStatus("PAID");
    }

    // Pending Consumers Count
    public long getPendingCount() {
        return repository.countByBillStatus("LINK_SENT");
    }

}