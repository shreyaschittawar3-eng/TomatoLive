
package com.tomatolive.service;

import com.tomatolive.entity.Order;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.OrderRepository;
import com.tomatolive.repository.RiderRepository;
import com.tomatolive.tracking.LiveTrackingService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DeliveryOtpService {

    private final OrderRepository orderRepository;
    private final RiderRepository riderRepository;
    private final LiveTrackingService liveTrackingService;

    public DeliveryOtpService(
            OrderRepository orderRepository,
            RiderRepository riderRepository,
            LiveTrackingService liveTrackingService) {

        this.orderRepository = orderRepository;
        this.riderRepository = riderRepository;
        this.liveTrackingService = liveTrackingService;
    }

    @Transactional
    public Order verifyOtp(Long orderId, String otp) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));

        if (order.getRider() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No rider assigned to this order");
        }

        if (!"OUT_FOR_DELIVERY".equals(order.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order is not out for delivery");
        }

        if (order.isOtpVerified()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "OTP already verified");
        }

        if (order.getDeliveryOtp() == null ||
                !order.getDeliveryOtp().equals(otp)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid OTP");
        }

        // 1. Verify OTP and complete the order
        order.setOtpVerified(true);
        order.setStatus("DELIVERED");

        Order updatedOrder = orderRepository.save(order);

        // 2. Release rider capacity
        Rider rider = order.getRider();

        int currentCount = rider.getCurrentOrderCount() == null
                ? 0 : rider.getCurrentOrderCount();

        if (currentCount > 0) {
            currentCount--;
        }

        rider.setCurrentOrderCount(currentCount);

        // 3. Make rider available if capacity is free
        rider.setAvailable(
                rider.getCapacity() != null &&
                currentCount < rider.getCapacity()
        );

        riderRepository.save(rider);

        // 4. Broadcast live tracking update
        liveTrackingService.broadcastOrderStatus(updatedOrder);

        return updatedOrder;
    }
}
