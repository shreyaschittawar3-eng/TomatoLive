
package com.tomatolive.dto;

public class RiderResponse {

    private Long riderId;
    private String name;
    private String phone;
    private Boolean available;
    private Integer capacity;
    private Integer currentOrderCount;

    public RiderResponse() {
    }

    public RiderResponse(
            Long riderId,
            String name,
            String phone,
            Boolean available,
            Integer capacity,
            Integer currentOrderCount) {

        this.riderId = riderId;
        this.name = name;
        this.phone = phone;
        this.available = available;
        this.capacity = capacity;
        this.currentOrderCount = currentOrderCount;
    }

    public Long getRiderId() {
        return riderId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public Boolean getAvailable() {
        return available;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getCurrentOrderCount() {
        return currentOrderCount;
    }
}
