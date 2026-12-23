
package com.tomatolive.repository;

import com.tomatolive.entity.DispatchAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DispatchAssignmentRepository
        extends JpaRepository<DispatchAssignment, Long> {

    Optional<DispatchAssignment> findByOrderId(Long orderId);

}
