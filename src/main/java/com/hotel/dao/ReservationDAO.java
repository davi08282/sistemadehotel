package com.hotel.dao;

import com.hotel.model.Reservation;
import java.util.List;

public interface ReservationDAO {
    void insert(Reservation reservation);
    void update(Reservation reservation);
    List<Reservation> list();
    List<Reservation> findByGuestName(String guestName); // Para a operação de busca por hóspede
    Reservation findById(int id);
}