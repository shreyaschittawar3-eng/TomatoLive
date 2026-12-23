
package com.tomatolive.service;

import com.tomatolive.dto.CreateOrderRequest;
import com.tomatolive.entity.Order;
import com.tomatolive.entity.Restaurant;
import com.tomatolive.messaging.OrderDispatchProducer;
import com.tomatolive.repository.OrderRepository;
import com.tomatolive.repository.RestaurantRepository;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantRepository restaurantRepository;
    private final OrderDispatchProducer dispatchProducer;

    private static final SecureRandom RANDOM = new SecureRandom();

    public OrderService(
            OrderRepository orderRepository,
            RestaurantRepository restaurantRepository,
            OrderDispatchProducer dispatchProducer) {

        this.orderRepository = orderRepository;
        this.restaurantRepository = restaurantRepository;
        this.dispatchProducer = dispatchProducer;
    }

    public Order createOrder(CreateOrderRequest request) {

        Restaurant restaurant = restaurantRepository
                .findById(request.getRestaurantId())
                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found"));

        Order order = new Order();

        order.setCustomerName(request.getCustomerName());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setDeliveryLatitude(request.getDeliveryLatitude());
        order.setDeliveryLongitude(request.getDeliveryLongitude());
        order.setRestaurant(restaurant);
        order.setStatus("CREATED");

        // Generate a secure six-digit delivery OTP
        String otp = String.format("%06d", RANDOM.nextInt(1_000_000));
        order.setDeliveryOtp(otp);
        order.setOtpVerified(false);

        Order savedOrder = orderRepository.save(order);

        dispatchProducer.sendDispatchRequest(savedOrder.getId());

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with ID: " + id));
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }
}
