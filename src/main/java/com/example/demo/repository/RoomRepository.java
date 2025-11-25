package com.example.demo.repository;

import com.example.demo.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, String> {
    @Query("SELECT r FROM Room r WHERE r.roomStatus.name = 'Available'")
    List<Room> findAvailableRooms();
    
    @Query("SELECT r FROM Room r WHERE r.id NOT IN " +
           "(SELECT rr.id FROM Reservation res JOIN res.rooms rr " +
           "WHERE res.checkOut > :checkIn AND res.checkIn < :checkOut)")
    List<Room> findAvailableRoomsByDateRange(@Param("checkIn") LocalDate checkIn, 
                                              @Param("checkOut") LocalDate checkOut);
}
