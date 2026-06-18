package com.hotel.dao;

import com.hotel.model.Guest;
import com.hotel.utils.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GuestDAOImpl implements GuestDAO {

    @Override
    public void insert(Guest guest) {
        String sql = "INSERT INTO Guests (name, cpf, phone, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getCpf());
            stmt.setString(3, guest.getPhone());
            stmt.setString(4, guest.getEmail());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir hóspede: ", e);
        }
    }

    @Override
    public void update(Guest guest) {
        String sql = "UPDATE Guests SET name = ?, cpf = ?, phone = ?, email = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getCpf());
            stmt.setString(3, guest.getPhone());
            stmt.setString(4, guest.getEmail());
            stmt.setInt(5, guest.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar hóspede: ", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM Guests WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar hóspede: ", e);
        }
    }

    @Override
    public List<Guest> list() {
        List<Guest> guests = new ArrayList<>();
        String sql = "SELECT * FROM Guests";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Guest guest = new Guest(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("cpf"),
                        rs.getString("phone"),
                        rs.getString("email")
                );
                guests.add(guest);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar hóspedes: ", e);
        }
        return guests;
    }

    @Override
    public Guest findById(int id) {
        String sql = "SELECT * FROM Guests WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Guest(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("cpf"),
                            rs.getString("phone"),
                            rs.getString("email")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar hóspede por ID: ", e);
        }
        return null;
    }
}