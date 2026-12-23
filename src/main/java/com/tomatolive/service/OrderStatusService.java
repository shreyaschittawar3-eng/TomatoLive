
package com.tomatolive.service;

import com.tomatolive.dto.OrderStatusRequest;
import com.tomatolive.entity.Order;
import com.tomatolive.repository.OrderRepository;
import com.tomatolive.tracking.LiveTrackingService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderStatusService {

    private final OrderRepository orderRepository;
    private final LiveTrackingService liveTrackingService;

    public OrderStatusService(
            OrderRepository orderRepository,
            LiveTrackingService liveTrackingService) {

        this.orderRepository = orderRepository;
        this.liveTrackingService = liveTrackingService;
    }

    @Transactional
    public Order updateStatus(Long orderId, OrderStatusRequest request) {

        // 1. Find order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));

        String currentStatus = order.getStatus();
        String newStatus = request.getStatus().toUpperCase();

        // 2. Check rider assignment
        if (order.getRider() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No rider assigned to this order");
        }

        // 3. Validate status transition
        boolean validTransition =
                ("ASSIGNED".equals(currentStatus)
                        && "PICKED_UP".equals(newStatus))
                ||
                ("PICKED_UP".equals(currentStatus)
                        && "OUT_FOR_DELIVERY".equals(newStatus));

        if (!validTransition) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid status transition. Allowed: ASSIGNED -> PICKED_UP -> OUT_FOR_DELIVERY. Use OTP verification for DELIVERED.");
        }

        // 4. Update status
        order.setStatus(newStatus);

        Order updatedOrder = orderRepository.save(order);

        // 5. Broadcast live tracking update
        liveTrackingService.broadcastOrderStatus(updatedOrder);

        return updatedOrder;
    }
}
