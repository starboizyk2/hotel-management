package com.example.demo.service;

import com.example.demo.entity.RoomStatus;
import com.example.demo.repository.RoomStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RoomStatusService {
    @Autowired
    private RoomStatusRepository roomStatusRepository;

    public List<RoomStatus> getAllRoomStatuses() {
        return roomStatusRepository.findAll();
    }

    public Optional<RoomStatus> getRoomStatusById(String id) {
        return roomStatusRepository.findById(id);
    }
}
