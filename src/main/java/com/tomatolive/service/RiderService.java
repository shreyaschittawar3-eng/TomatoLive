package com.tomatolive.service;

import com.tomatolive.dto.RiderRequest;
import com.tomatolive.entity.Rider;
import com.tomatolive.repository.RiderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public Rider addRider(RiderRequest request) {

        Rider rider = new Rider();

        rider.setName(request.getName());
        rider.setPhone(request.getPhone());
        rider.setLatitude(request.getLatitude());
        rider.setLongitude(request.getLongitude());
        rider.setCapacity(
                request.getCapacity() == null ? 1 : request.getCapacity()
        );

        rider.setAvailable(true);
        rider.setCurrentOrderCount(0);

        return riderRepository.save(rider);
    }

    public List<Rider> getAllRiders() {
        return riderRepository.findAll();
    }

    public Rider getRiderById(Long id) {
        return riderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Rider not found with ID: " + id));
    }
}