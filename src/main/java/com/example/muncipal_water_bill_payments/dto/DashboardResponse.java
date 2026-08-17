package com.example.muncipal_water_bill_payments.dto;

public class DashboardResponse {

    private long totalConsumers;
    private long paidConsumers;
    private long pendingConsumers;
    private double totalRevenue;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalConsumers,
                             long paidConsumers,
                             long pendingConsumers,
                             double totalRevenue) {

        this.totalConsumers = totalConsumers;
        this.paidConsumers = paidConsumers;
        this.pendingConsumers = pendingConsumers;
        this.totalRevenue = totalRevenue;
    }

    public long getTotalConsumers() {
        return totalConsumers;
    }

    public void setTotalConsumers(long totalConsumers) {
        this.totalConsumers = totalConsumers;
    }

    public long getPaidConsumers() {
        return paidConsumers;
    }

    public void setPaidConsumers(long paidConsumers) {
        this.paidConsumers = paidConsumers;
    }

    public long getPendingConsumers() {
        return pendingConsumers;
    }

    public void setPendingConsumers(long pendingConsumers) {
        this.pendingConsumers = pendingConsumers;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}