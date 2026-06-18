package com.hotel.dao;

import com.hotel.model.Guest;
import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.utils.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAOImpl implements ReservationDAO {

    private final GuestDAO guestDAO = new GuestDAOImpl();
    private final RoomDAO roomDAO = new RoomDAOImpl();

    @Override
    public void insert(Reservation reservation) {
        String sql = "INSERT INTO Reservations (guest_id, room_id, check_in, check_out, total_amount) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservation.getGuest().getId());
            stmt.setInt(2, reservation.getRoom().getId());
            stmt.setDate(3, Date.valueOf(reservation.getCheckIn()));

            if (reservation.getCheckOut() != null) {
                stmt.setDate(4, Date.valueOf(reservation.getCheckOut()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setDouble(5, reservation.getTotalAmount());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao realizar check-in (inserir reserva): ", e);
        }
    }

    @Override
    public void update(Reservation reservation) {
        String sql = "UPDATE Reservations SET guest_id = ?, room_id = ?, check_in = ?, check_out = ?, total_amount = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservation.getGuest().getId());
            stmt.setInt(2, reservation.getRoom().getId());
            stmt.setDate(3, Date.valueOf(reservation.getCheckIn()));

            if (reservation.getCheckOut() != null) {
                stmt.setDate(4, Date.valueOf(reservation.getCheckOut()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setDouble(5, reservation.getTotalAmount());
            stmt.setInt(6, reservation.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar reserva (check-out): ", e);
        }
    }

    @Override
    public List<Reservation> list() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM Reservations";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Guest guest = guestDAO.findById(rs.getInt("guest_id"));
                Room room = roomDAO.findById(rs.getInt("room_id"));

                // Se por algum motivo o hóspede ou quarto sumiram do banco, ignora para não quebrar a tabela
                if (guest == null || room == null) continue;

                LocalDate checkIn = rs.getDate("check_in").toLocalDate();

                Date dbCheckOut = rs.getDate("check_out");
                LocalDate checkOut = (dbCheckOut != null) ? dbCheckOut.toLocalDate() : null;

                Reservation res = new Reservation(
                        rs.getInt("id"),
                        guest,
                        room,
                        checkIn,
                        checkOut,
                        rs.getDouble("total_amount")
                );
                reservations.add(res);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar reservas: ", e);
        }
        return reservations;
    }

    @Override
    public List<Reservation> findByGuestName(String guestName) {
        return List.of();
    }

    @Override
    public Reservation findById(int id) {
        String sql = "SELECT * FROM Reservations WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Guest guest = guestDAO.findById(rs.getInt("guest_id"));
                    Room room = roomDAO.findById(rs.getInt("room_id"));

                    LocalDate checkIn = rs.getDate("check_in").toLocalDate();
                    Date dbCheckOut = rs.getDate("check_out");
                    LocalDate checkOut = (dbCheckOut != null) ? dbCheckOut.toLocalDate() : null;

                    return new Reservation(
                            rs.getInt("id"),
                            guest,
                            room,
                            checkIn,
                            checkOut,
                            rs.getDouble("total_amount")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar reserva por ID: ", e);
        }
        return null;
    }
}