
package com.tomatolive.service;

import com.tomatolive.dto.RiderLocationRequest;
import com.tomatolive.entity.Rider;
import com.tomatolive.entity.RiderLocation;
import com.tomatolive.repository.RiderLocationRepository;
import com.tomatolive.repository.RiderRepository;
import com.tomatolive.tracking.LiveTrackingService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RiderLocationService {

    private final RiderLocationRepository locationRepository;
    private final RiderRepository riderRepository;
    private final LiveTrackingService liveTrackingService;

    public RiderLocationService(
            RiderLocationRepository locationRepository,
            RiderRepository riderRepository,
            LiveTrackingService liveTrackingService) {

        this.locationRepository = locationRepository;
        this.riderRepository = riderRepository;
        this.liveTrackingService = liveTrackingService;
    }

    @Transactional
    public RiderLocation updateLocation(RiderLocationRequest request) {

        Rider rider = riderRepository.findById(request.getRiderId())
                .orElseThrow(() ->
                        new RuntimeException("Rider not found"));

        rider.setLatitude(request.getLatitude());
        rider.setLongitude(request.getLongitude());

        riderRepository.save(rider);

        RiderLocation location = new RiderLocation();
        location.setRider(rider);
        location.setLatitude(request.getLatitude());
        location.setLongitude(request.getLongitude());

        RiderLocation savedLocation =
                locationRepository.save(location);

        liveTrackingService.broadcastLocation(rider.getId());

        return savedLocation;
    }

    public List<RiderLocation> getLocationHistory(Long riderId) {

        Rider rider = riderRepository.findById(riderId)
                .orElseThrow(() ->
                        new RuntimeException("Rider not found"));

        return locationRepository
                .findByRiderOrderByRecordedAtDesc(rider);
    }
}
