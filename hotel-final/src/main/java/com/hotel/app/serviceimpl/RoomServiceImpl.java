package com.hotel.app.serviceimpl;

import com.hotel.app.exception.ResourceNotFoundException;
import com.hotel.app.model.Room;
import com.hotel.app.repository.RoomRepository;
import com.hotel.app.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Autowired
    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public Room getRoomById(String id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
    }

    @Override
    public Room updateRoom(String id, Room updatedRoom) {
        Room existing = getRoomById(id);
        existing.setRoomNumber(updatedRoom.getRoomNumber());
        existing.setRoomType(updatedRoom.getRoomType());
        existing.setPricePerDay(updatedRoom.getPricePerDay());
        existing.setCapacity(updatedRoom.getCapacity());
        existing.setStatus(updatedRoom.getStatus());
        existing.setDescription(updatedRoom.getDescription());
        return roomRepository.save(existing);
    }

    @Override
    public void deleteRoom(String id) {
        getRoomById(id);
        roomRepository.deleteById(id);
    }
}
