
package com.tomatolive.tracking;

import com.tomatolive.entity.Order;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.OrderRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class LiveTrackingService {

    private final SimpMessagingTemplate messagingTemplate;
    private final OrderRepository orderRepository;

    public LiveTrackingService(
            SimpMessagingTemplate messagingTemplate,
            OrderRepository orderRepository) {
        this.messagingTemplate = messagingTemplate;
        this.orderRepository = orderRepository;
    }

    public void broadcastLocation(Long riderId) {

        var orders = orderRepository.findAll();

        for (Order order : orders) {

            Rider rider = order.getRider();

            if (rider != null && rider.getId().equals(riderId)) {
                broadcastOrderStatus(order);
            }
        }
    }

    public void broadcastOrderStatus(Order order) {

        Rider rider = order.getRider();

        TrackingMessage message = new TrackingMessage(
                order.getId(),
                rider != null ? rider.getId() : null,
                rider != null ? rider.getLatitude() : null,
                rider != null ? rider.getLongitude() : null,
                order.getStatus()
        );

        messagingTemplate.convertAndSend(
                "/topic/tracking/" + order.getId(),
                message
        );
    }
}
