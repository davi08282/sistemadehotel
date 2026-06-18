package com.hotel.dao;

import com.hotel.model.Room;
import com.hotel.utils.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomDAOImpl implements RoomDAO {

    @Override
    public void insert(Room room) {
        String sql = "INSERT INTO Rooms (number, type, daily_rate, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, room.getNumber());
            stmt.setString(2, room.getType());
            stmt.setDouble(3, room.getDailyRate());
            stmt.setString(4, room.getStatus());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir quarto: ", e);
        }
    }

    @Override
    public void update(Room room) {
        String sql = "UPDATE Rooms SET number = ?, type = ?, daily_rate = ?, status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, room.getNumber());
            stmt.setString(2, room.getType());
            stmt.setDouble(3, room.getDailyRate());
            stmt.setString(4, room.getStatus());
            stmt.setInt(5, room.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar quarto: ", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM Rooms WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar quarto: ", e);
        }
    }

    @Override
    public List<Room> list() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("number"),
                        rs.getString("type"),
                        rs.getDouble("daily_rate"),
                        rs.getString("status")
                );
                room.setId(rs.getInt("id"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar quartos: ", e);
        }
        return rooms;
    }

    @Override
    public Room findById(int identifier) {
        // Procura na coluna 'number' (o 101) ou na coluna 'id' por segurança
        String sql = "SELECT * FROM Rooms WHERE number = ? OR id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, identifier);
            stmt.setInt(2, identifier);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Room room = new Room(
                            rs.getInt("number"),
                            rs.getString("type"),
                            rs.getDouble("daily_rate"),
                            rs.getString("status")
                    );
                    room.setId(rs.getInt("id")); // Aqui resgatamos o ID real (ex: 1) para o Java guardar
                    return room;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar quarto no banco: ", e);
        }
        return null;
    }

    @Override
    public Room findByNumber(int number) {
        return null;
    }
}