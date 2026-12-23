
package com.tomatolive.service;

import com.tomatolive.dto.DispatchResponse;
import com.tomatolive.entity.DispatchAssignment;
import com.tomatolive.entity.Order;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.DispatchAssignmentRepository;
import com.tomatolive.repository.OrderRepository;
import com.tomatolive.repository.RiderRepository;
import com.tomatolive.util.DistanceUtil;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;

@Service
public class DispatchService {

    private final OrderRepository orderRepository;
    private final RiderRepository riderRepository;
    private final DispatchAssignmentRepository assignmentRepository;

    public DispatchService(
            OrderRepository orderRepository,
            RiderRepository riderRepository,
            DispatchAssignmentRepository assignmentRepository) {

        this.orderRepository = orderRepository;
        this.riderRepository = riderRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public DispatchResponse assignNearestRider(Long orderId) {

        // 1. Find the order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found"
                ));

        // 2. Check whether the order is already assigned
        if (assignmentRepository.findByOrderId(orderId).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Order already has a rider assigned"
            );
        }

        // 3. Find the nearest available rider with capacity
        Rider nearestRider = riderRepository.findByAvailableTrue()
                .stream()
                .filter(rider ->
                        rider.getCurrentOrderCount() != null
                        && rider.getCapacity() != null
                        && rider.getCurrentOrderCount() < rider.getCapacity()
                )
                .filter(rider ->
                        rider.getLatitude() != null
                        && rider.getLongitude() != null
                )
                .min(Comparator.comparingDouble(rider ->
                        DistanceUtil.calculateDistance(
                                order.getRestaurant().getLatitude(),
                                order.getRestaurant().getLongitude(),
                                rider.getLatitude(),
                                rider.getLongitude()
                        )
                ))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No available rider found"
                ));

        // 4. Calculate distance
        double distance = DistanceUtil.calculateDistance(
                order.getRestaurant().getLatitude(),
                order.getRestaurant().getLongitude(),
                nearestRider.getLatitude(),
                nearestRider.getLongitude()
        );

        // 5. Create dispatch assignment
        DispatchAssignment assignment = new DispatchAssignment();

        assignment.setOrder(order);
        assignment.setRider(nearestRider);
        assignment.setDistanceKm(distance);
        assignment.setStatus("ASSIGNED");

        assignmentRepository.save(assignment);

        // 6. Update rider capacity
        nearestRider.setCurrentOrderCount(
                nearestRider.getCurrentOrderCount() + 1
        );

        if (nearestRider.getCurrentOrderCount()
                >= nearestRider.getCapacity()) {
            nearestRider.setAvailable(false);
        }

        riderRepository.save(nearestRider);

        // 7. Update order status
        order.setRider(nearestRider);
        order.setStatus("ASSIGNED");

        orderRepository.save(order);

        // 8. Return dispatch response
        return new DispatchResponse(
                assignment.getId(),
                order.getId(),
                nearestRider.getId(),
                nearestRider.getName(),
                distance,
                "ASSIGNED"
        );
    }
}
