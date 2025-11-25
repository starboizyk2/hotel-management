package com.example.demo.service;

import com.example.demo.entity.ReservationStatus;
import com.example.demo.repository.ReservationStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservationStatusService {
    @Autowired
    private ReservationStatusRepository reservationStatusRepository;

    public List<ReservationStatus> getAllReservationStatuses() {
        return reservationStatusRepository.findAll();
    }
}
