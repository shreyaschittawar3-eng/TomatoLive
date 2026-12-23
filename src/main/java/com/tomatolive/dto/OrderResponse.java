
package com.tomatolive.dto;

import java.time.LocalDateTime;

public class OrderResponse {

    private Long orderId;
    private String customerName;
    private String status;
    private Long restaurantId;
    private Long riderId;
    private LocalDateTime createdAt;

    public OrderResponse() {
    }

    public OrderResponse(
            Long orderId,
            String customerName,
            String status,
            Long restaurantId,
            Long riderId,
            LocalDateTime createdAt) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.status = status;
        this.restaurantId = restaurantId;
        this.riderId = riderId;
        this.createdAt = createdAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public Long getRiderId() {
        return riderId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
