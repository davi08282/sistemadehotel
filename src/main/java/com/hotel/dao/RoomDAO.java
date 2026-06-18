package com.hotel.dao;

import com.hotel.model.Room;
import java.util.List;

public interface RoomDAO {
    void insert(Room room);
    void update(Room room);
    void delete(int id);
    List<Room> list();
    Room findById(int id); // Essencial para vincular o quarto na reserva
    Room findByNumber(int number); // Útil para buscar um quarto pelo número digitado
}