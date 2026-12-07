
package com.bookease.backend.repository;

import com.bookease.backend.entity.Availability;
import com.bookease.backend.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvailabilityRepository extends JpaRepository<Availability, Long> {

    List<Availability> findByDoctor(Doctor doctor);

}
