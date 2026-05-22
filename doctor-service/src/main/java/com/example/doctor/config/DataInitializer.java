package com.example.doctor.config;

import com.example.doctor.entity.Doctor;
import com.example.doctor.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Seeds the H2 database with sample doctors on every startup.
 * Clears existing rows first so edits to this class show up after a doctor-service restart.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final DoctorRepository doctorRepository;

    @Override
    @Transactional
    public void run(String... args) {
        doctorRepository.deleteAll();

        List<Doctor> doctors = List.of(
                Doctor.builder()
                    .name("Dr. Adeeb Mansoor Ansari")
                    .specialization("Cardiology")
                    .availableSlots(new ArrayList<>(List.of(
                        "2024-12-26 09:00", "2024-12-26 11:00",
                        "2024-12-27 10:00", "2024-12-27 14:00"
                    )))
                    .build(),
                Doctor.builder()
                    .name("Dr. Tushar Chhabra")
                    .specialization("Dermatology")
                    .availableSlots(new ArrayList<>(List.of(
                        "2024-12-26 10:00", "2024-12-26 15:00",
                        "2024-12-28 09:00", "2024-12-28 13:00"
                    )))
                    .build(),
                Doctor.builder()
                    .name("Dr. Savi karan pal Singh")
                    .specialization("Pediatrics")
                    .availableSlots(new ArrayList<>(List.of(
                        "2024-12-27 09:00", "2024-12-27 11:00",
                        "2024-12-29 10:00", "2024-12-29 15:00"
                    )))
                    .build(),
                Doctor.builder()
                    .name("Dr. Vedant Deopa")
                    .specialization("Orthopedics")
                    .availableSlots(new ArrayList<>(List.of(
                        "2024-12-26 14:00", "2024-12-26 16:00",
                        "2024-12-30 09:00", "2024-12-30 11:00"
                    )))
                    .build()
            );

        doctorRepository.saveAll(doctors);
        log.info("✅ Seeded {} sample doctors into database", doctors.size());
    }
}
