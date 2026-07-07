package com.company.order_core_api.dto;

public class OrderResponse {

    // The baseline: Securely using an Integer
    private String orderId;
    private Double amount;
    private String status;

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
}
