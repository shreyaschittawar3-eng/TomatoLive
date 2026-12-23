
package com.tomatolive.tracking;

import com.tomatolive.entity.Order;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class TrackingService {

    private final OrderRepository orderRepository;

    public TrackingService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Map<String, Object> getOrderTracking(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Rider rider = order.getRider();

        Map<String, Object> trackingData = new HashMap<>();

        trackingData.put("orderId", order.getId());
        trackingData.put("orderStatus", order.getStatus());

        trackingData.put("riderId",
                rider != null ? rider.getId() : null);

        trackingData.put("riderName",
                rider != null ? rider.getName() : "Not assigned");

        trackingData.put("riderLatitude",
                rider != null ? rider.getLatitude() : null);

        trackingData.put("riderLongitude",
                rider != null ? rider.getLongitude() : null);

        trackingData.put("deliveryLatitude",
                order.getDeliveryLatitude());

        trackingData.put("deliveryLongitude",
                order.getDeliveryLongitude());

        return trackingData;
    }
}
