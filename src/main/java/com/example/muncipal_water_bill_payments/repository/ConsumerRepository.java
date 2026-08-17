package com.example.muncipal_water_bill_payments.repository;

import com.example.muncipal_water_bill_payments.entity.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsumerRepository extends JpaRepository<Consumer, Long> {

    // Search consumer by mobile number
    Optional<Consumer> findByMobile(String mobile);

    // Search consumers by bill status
    List<Consumer> findByBillStatus(String billStatus);

    // Search consumers by payment status
    List<Consumer> findByPaymentStatus(String paymentStatus);
    long countByPaymentStatus(String paymentStatus);

    long countByBillStatus(String billStatus);
}