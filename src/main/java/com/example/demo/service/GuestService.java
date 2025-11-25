package com.example.demo.service;

import com.example.demo.entity.Guest;
import com.example.demo.repository.GuestRepository;
import com.example.demo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GuestService {
    @Autowired
    private GuestRepository guestRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    public Optional<Guest> getGuestById(String id) {
        return guestRepository.findById(id);
    }

    public Guest saveGuest(Guest guest) {
        // Kiểm tra trùng email khi tạo mới hoặc cập nhật
        if (guest.getId() == null || guest.getId().isEmpty()) {
            // Tạo mới - kiểm tra email đã tồn tại chưa
            Optional<Guest> existingGuest = guestRepository.findByEmail(guest.getEmail());
            if (existingGuest.isPresent()) {
                throw new IllegalArgumentException("Email " + guest.getEmail() + " đã được sử dụng!");
            }
        } else {
            // Cập nhật - kiểm tra email trùng với khách hàng khác
            Optional<Guest> existingGuest = guestRepository.findByEmail(guest.getEmail());
            if (existingGuest.isPresent() && !existingGuest.get().getId().equals(guest.getId())) {
                throw new IllegalArgumentException("Email " + guest.getEmail() + " đã được sử dụng bởi khách hàng khác!");
            }
        }
        
        return guestRepository.save(guest);
    }

    public void deleteGuest(String id) {
        guestRepository.deleteById(id);
    }

    public Optional<Guest> getGuestByEmail(String email) {
        return guestRepository.findByEmail(email);
    }
    
    public List<Guest> searchGuests(String keyword) {
        return guestRepository.findAll().stream()
            .filter(g -> g.getFullName().toLowerCase().contains(keyword.toLowerCase()) ||
                        g.getEmail().toLowerCase().contains(keyword.toLowerCase()) ||
                        (g.getPhone() != null && g.getPhone().contains(keyword)) ||
                        (g.getAddress() != null && g.getAddress().toLowerCase().contains(keyword.toLowerCase())))
            .collect(Collectors.toList());
    }
    
    public boolean hasReservations(String guestId) {
        // Kiểm tra xem khách hàng có đặt phòng nào không
        return reservationRepository.findAll().stream()
            .anyMatch(reservation -> reservation.getGuest().getId().equals(guestId));
    }
}
