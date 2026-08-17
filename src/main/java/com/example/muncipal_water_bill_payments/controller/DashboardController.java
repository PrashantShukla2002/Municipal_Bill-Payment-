package com.example.muncipal_water_bill_payments.controller;

import com.example.muncipal_water_bill_payments.dto.DashboardResponse;
import com.example.muncipal_water_bill_payments.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public DashboardResponse getDashboard() {
        return dashboardService.getDashboardData();
    }
}