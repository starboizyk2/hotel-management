package com.example.demo.repository;

import com.example.demo.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ReservationStatusRepository extends JpaRepository<ReservationStatus, String> {
    Optional<ReservationStatus> findByName(String name);
}
