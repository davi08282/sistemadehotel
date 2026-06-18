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

    // REGRA: Realizar o Check-in e mudar o status do quarto para Ocupado
    public void performCheckIn(Reservation reservation) {
        // Validação crucial: evita o erro de "room is null" caso o objeto venha vazio
        if (reservation == null || reservation.getRoom() == null) {
            throw new IllegalArgumentException("Erro: Quarto inválido ou não selecionado!");
        }

        if (reservation.getGuest() == null) {
            throw new IllegalArgumentException("Erro: Hóspede inválido ou não selecionado!");
        }

        Room room = reservation.getRoom();

        // Validação: Não permite check-in em quartos ocupados
        if ("Occupied".equalsIgnoreCase(room.getStatus())) {
            throw new IllegalArgumentException("Erro: Este quarto já está ocupado por outro hóspede!");
        }

        // Altera o status do quarto para Ocupado
        room.setStatus("Occupied");
        roomDAO.update(room); // Atualiza o quarto no banco de dados

        // Define a data de check-in como a data atual caso não venha preenchida
        if (reservation.getCheckIn() == null) {
            reservation.setCheckIn(LocalDate.now());
        }

        // Insere a nova reserva no banco
        reservationDAO.insert(reservation);
    }

    // REGRA: Realizar o Check-out, calcular o valor total e liberar o quarto
    public void performCheckOut(int reservationId, LocalDate checkOutDate) {
        Reservation reservation = reservationDAO.findById(reservationId);

        if (reservation == null) {
            throw new IllegalArgumentException("Erro: Reserva não encontrada!");
        }

        if (reservation.getCheckOut() != null) {
            throw new IllegalArgumentException("Erro: Esta reserva já teve o check-out realizado!");
        }

        // Configura a data de saída
        reservation.setCheckOut(checkOutDate);

        // Calcula a quantidade de dias (diárias) entre o check-in e check-out
        long days = ChronoUnit.DAYS.between(reservation.getCheckIn(), checkOutDate);

        // Se o hóspede sair no mesmo dia, cobramos pelo menos 1 diária
        if (days <= 0) {
            days = 1;
        }

        // REGRA: Total = número de dias x valor da diária
        if (reservation.getRoom() != null) {
            double dailyRate = reservation.getRoom().getDailyRate();
            double totalAmount = days * dailyRate;
            reservation.setTotalAmount(totalAmount);

            // REGRA: Após o check-out, o quarto volta a ficar Disponível
            Room room = reservation.getRoom();
            room.setStatus("Available");
            roomDAO.update(room);
        }

        // Atualiza a reserva com o valor final e data de check-out no banco
        reservationDAO.update(reservation);
    }

    // Métodos utilitários de listagem e busca para os controladores usarem
    public List<Reservation> listAllReservations() {
        return reservationDAO.list();
    }
}