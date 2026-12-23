
package com.tomatolive.repository;

import com.tomatolive.entity.RiderLocation;
import com.tomatolive.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiderLocationRepository
        extends JpaRepository<RiderLocation, Long> {

    List<RiderLocation> findByRiderOrderByRecordedAtDesc(
            Rider rider
    );

}
