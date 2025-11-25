package com.example.demo.service;

import com.example.demo.entity.Room;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoomById(String id) {
        return roomRepository.findById(id);
    }

    public Room saveRoom(Room room) {
        // Đảm bảo id là null nếu empty string (để @PrePersist sinh UUID)
        if (room.getId() != null && room.getId().trim().isEmpty()) {
            room.setId(null);
        }
        
        // Kiểm tra trùng số phòng khi tạo mới hoặc cập nhật
        if (room.getId() == null || room.getId().isEmpty()) {
            // Tạo mới - kiểm tra số phòng đã tồn tại chưa
            List<Room> existingRooms = roomRepository.findAll().stream()
                .filter(r -> r.getRoomNumber().equals(room.getRoomNumber()))
                .collect(Collectors.toList());
            
            if (!existingRooms.isEmpty()) {
                throw new IllegalArgumentException("Số phòng " + room.getRoomNumber() + " đã tồn tại!");
            }
        } else {
            // Cập nhật - kiểm tra số phòng trùng với phòng khác
            List<Room> existingRooms = roomRepository.findAll().stream()
                .filter(r -> r.getRoomNumber().equals(room.getRoomNumber()) 
                         && !r.getId().equals(room.getId()))
                .collect(Collectors.toList());
            
            if (!existingRooms.isEmpty()) {
                throw new IllegalArgumentException("Số phòng " + room.getRoomNumber() + " đã được sử dụng cho phòng khác!");
            }
        }
        
        return roomRepository.save(room);
    }

    public void deleteRoom(String id) {
        roomRepository.deleteById(id);
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findAvailableRooms();
    }

    public List<Room> getAvailableRoomsByDateRange(LocalDate checkIn, LocalDate checkOut) {
        return roomRepository.findAvailableRoomsByDateRange(checkIn, checkOut);
    }
    
    public List<Room> searchRooms(String keyword) {
        return roomRepository.findAll().stream()
            .filter(r -> r.getRoomNumber().toLowerCase().contains(keyword.toLowerCase()) ||
                        (r.getNote() != null && r.getNote().toLowerCase().contains(keyword.toLowerCase())) ||
                        r.getRoomType().getName().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    public List<Room> getRoomsByType(String roomTypeId) {
        return roomRepository.findAll().stream()
            .filter(r -> r.getRoomType().getId().equals(roomTypeId))
            .collect(Collectors.toList());
    }
    
    public List<Room> getRoomsByStatus(String roomStatusId) {
        return roomRepository.findAll().stream()
            .filter(r -> r.getRoomStatus().getId().equals(roomStatusId))
            .collect(Collectors.toList());
    }
    
    public boolean isRoomInUse(String roomId) {
        // Kiểm tra xem phòng có trong bất kỳ reservation nào không
        return reservationRepository.findAll().stream()
            .anyMatch(reservation -> reservation.getRooms() != null && 
                reservation.getRooms().stream()
                    .anyMatch(room -> room.getId() != null && room.getId().equals(roomId)));
    }
}
