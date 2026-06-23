package com.hotel.services;

import com.hotel.dao.ReservationDAO;
import com.hotel.dao.ReservationDAOImpl;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Reservation;
import com.hotel.model.Room;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class ReservationService {

    private final ReservationDAO reservationDAO = new ReservationDAOImpl();
    private final RoomDAO roomDAO = new RoomDAOImpl();

    public void performCheckIn(Reservation reservation) {
        if (reservation == null || reservation.getRoom() == null) {
            throw new IllegalArgumentException("Erro: Quarto inválido ou não selecionado!");
        }

        if (reservation.getGuest() == null) {
            throw new IllegalArgumentException("Erro: Hóspede inválido ou não selecionado!");
        }

        Room room = reservation.getRoom();

        if ("Occupied".equalsIgnoreCase(room.getStatus())) {
            throw new IllegalArgumentException("Erro: Este quarto já está ocupado por outro hóspede!");
        }

        room.setStatus("Occupied");
        roomDAO.update(room);

        if (reservation.getCheckIn() == null) {
            reservation.setCheckIn(LocalDate.now());
        }

        reservationDAO.insert(reservation);
    }

    public void performCheckOut(int reservationId, LocalDate checkOutDate) {
        Reservation reservation = reservationDAO.findById(reservationId);

        if (reservation == null) {
            throw new IllegalArgumentException("Erro: Reserva não encontrada!");
        }

        if (reservation.getCheckOut() != null) {
            throw new IllegalArgumentException("Erro: Esta reserva já teve o check-out realizado!");
        }

        reservation.setCheckOut(checkOutDate);

        long days = ChronoUnit.DAYS.between(reservation.getCheckIn(), checkOutDate);

        if (days <= 0) {
            days = 1;
        }

        if (reservation.getRoom() != null) {
            double dailyRate = reservation.getRoom().getDailyRate();
            double totalAmount = days * dailyRate;
            reservation.setTotalAmount(totalAmount);

            Room room = reservation.getRoom();
            room.setStatus("Available");
            roomDAO.update(room);
        }

        reservationDAO.update(reservation);
    }

    public List<Reservation> listAllReservations() {
        return reservationDAO.list();
    }
}