package com.tomatolive.messaging;

import com.tomatolive.config.RabbitMQConfig;
import com.tomatolive.service.DispatchService;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderDispatchConsumer {

    private final DispatchService dispatchService;

    public OrderDispatchConsumer(DispatchService dispatchService) {
        this.dispatchService = dispatchService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void processDispatchRequest(Long orderId) {

        System.out.println("Processing dispatch for order: " + orderId);

        dispatchService.assignNearestRider(orderId);

        System.out.println("Dispatch completed for order: " + orderId);
    }
}