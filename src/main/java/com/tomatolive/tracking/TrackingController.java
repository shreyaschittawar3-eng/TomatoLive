package com.tomatolive.tracking;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @GetMapping("/{orderId}")
    public Map<String, Object> trackOrder(
            @PathVariable Long orderId) {
        return trackingService.getOrderTracking(orderId);
    }
}