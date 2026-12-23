package com.tomatolive.tracking;

public class TrackingMessage {

    private Long orderId;
    private Long riderId;
    private Double latitude;
    private Double longitude;
    private String status;

    public TrackingMessage() {
    }

    public TrackingMessage(
            Long orderId,
            Long riderId,
            Double latitude,
            Double longitude,
            String status) {

        this.orderId = orderId;
        this.riderId = riderId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getRiderId() {
        return riderId;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getStatus() {
        return status;
    }
}