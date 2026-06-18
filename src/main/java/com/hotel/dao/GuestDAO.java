package com.hotel.dao;

import com.hotel.model.Guest;
import java.util.List;

public interface GuestDAO {
    void insert(Guest guest);
    void update(Guest guest);
    void delete(int id);
    List<Guest> list();
    Guest findById(int id); // Útil para quando formos carregar a reserva!
}