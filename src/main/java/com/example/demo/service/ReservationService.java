package com.example.demo.service;

import com.example.demo.entity.Reservation;
import com.example.demo.entity.Room;
import com.example.demo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> getReservationById(String id) {
        return reservationRepository.findById(id);
    }

    public Reservation saveReservation(Reservation reservation) {
        calculateTotalAmount(reservation);
        return reservationRepository.save(reservation);
    }

    public void deleteReservation(String id) {
        reservationRepository.deleteById(id);
    }

    public List<Reservation> getReservationsByGuestId(String guestId) {
        return reservationRepository.findByGuestId(guestId);
    }

    private void calculateTotalAmount(Reservation reservation) {
        long nights = ChronoUnit.DAYS.between(reservation.getCheckIn(), reservation.getCheckOut());
        BigDecimal total = BigDecimal.ZERO;
        
        for (Room room : reservation.getRooms()) {
            BigDecimal roomTotal = room.getRoomType().getPricePerNight()
                .multiply(BigDecimal.valueOf(nights));
            total = total.add(roomTotal);
        }
        
        reservation.setTotalAmount(total);
    }
}
