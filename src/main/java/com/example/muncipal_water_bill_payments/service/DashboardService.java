package com.example.muncipal_water_bill_payments.service;

import com.example.muncipal_water_bill_payments.dto.DashboardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private ConsumerService consumerService;

    public DashboardResponse getDashboardData() {

        DashboardResponse dashboard = new DashboardResponse();

        dashboard.setTotalConsumers(
                consumerService.getConsumerCount());

        dashboard.setPaidConsumers(
                consumerService.getPaidCount());

        dashboard.setPendingConsumers(
                consumerService.getPendingCount());

        dashboard.setTotalRevenue(
                consumerService.getTotalRevenue());

        return dashboard;
    }
}