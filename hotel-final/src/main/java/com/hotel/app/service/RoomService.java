package com.hotel.app.service;

import com.hotel.app.model.Room;
import java.util.List;

public interface RoomService {
    Room createRoom(Room room);
    List<Room> getAllRooms();
    Room getRoomById(String id);
    Room updateRoom(String id, Room room);
    void deleteRoom(String id);
}
