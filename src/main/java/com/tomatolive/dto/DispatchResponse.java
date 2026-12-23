package com.tomatolive.dto;

public class DispatchResponse {

    private Long assignmentId;
    private Long orderId;
    private Long riderId;
    private String riderName;
    private Double distanceKm;
    private String status;

    public DispatchResponse() {
    }

    public DispatchResponse(
            Long assignmentId,
            Long orderId,
            Long riderId,
            String riderName,
            Double distanceKm,
            String status) {

        this.assignmentId = assignmentId;
        this.orderId = orderId;
        this.riderId = riderId;
        this.riderName = riderName;
        this.distanceKm = distanceKm;
        this.status = status;
    }

    public Long getAssignmentId() { return assignmentId; }
    public Long getOrderId() { return orderId; }
    public Long getRiderId() { return riderId; }
    public String getRiderName() { return riderName; }
    public Double getDistanceKm() { return distanceKm; }
    public String getStatus() { return status; }
}