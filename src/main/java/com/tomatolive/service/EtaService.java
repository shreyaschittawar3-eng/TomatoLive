
package com.tomatolive.service;

import com.tomatolive.entity.Order;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EtaService {

    private final OrderRepository orderRepository;

    private static final double AVERAGE_SPEED_KMPH = 25.0;

    public EtaService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Map<String, Object> calculateETA(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        Rider rider = order.getRider();

        if (rider == null ||
                rider.getLatitude() == null ||
                rider.getLongitude() == null) {
            throw new RuntimeException(
                    "Rider location is not available");
        }

        double distance = calculateDistance(
                rider.getLatitude(),
                rider.getLongitude(),
                order.getDeliveryLatitude(),
                order.getDeliveryLongitude()
        );

        int estimatedMinutes = (int) Math.ceil(
                (distance / AVERAGE_SPEED_KMPH) * 60
        );

        return Map.of(
                "orderId", orderId,
                "distanceKm", Math.round(distance * 100.0) / 100.0,
                "estimatedMinutes", estimatedMinutes,
                "averageSpeedKmph", AVERAGE_SPEED_KMPH
        );
    }

    private double calculateDistance(
            double lat1, double lon1,
            double lat2, double lon2) {

        final int EARTH_RADIUS_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) *
                Math.sin(latDistance / 2) +
                Math.cos(Math.toRadians(lat1)) *
                Math.cos(Math.toRadians(lat2)) *
                Math.sin(lonDistance / 2) *
                Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
        );

        return EARTH_RADIUS_KM * c;
    }
}
