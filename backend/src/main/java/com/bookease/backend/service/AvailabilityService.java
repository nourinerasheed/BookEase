
package com.bookease.backend.service;

import com.bookease.backend.entity.Availability;
import com.bookease.backend.entity.Doctor;
import com.bookease.backend.repository.AvailabilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    public List<Availability> findByDoctor(Doctor doctor) {
        return availabilityRepository.findByDoctor(doctor);
    }

    public Availability save(Availability availability) {
        return availabilityRepository.save(availability);
    }

    public void delete(Long id) {
        availabilityRepository.deleteById(id);
    }
}
