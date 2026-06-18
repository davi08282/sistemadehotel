package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart; // IMPORTANTE
import javafx.scene.control.Label;
import java.util.List;

public class DashboardController {

    @FXML private Label lblAvailableRooms;
    @FXML private Label lblOccupiedRooms;
    @FXML private PieChart pieChartOccupancy; // Novo componente do FXML adicionado aqui

    private final RoomDAO roomDAO = new RoomDAOImpl();

    // Método que o JavaFX roda automaticamente ao abrir a tela
    @FXML
    public void initialize() {
        updateOccupancyCounter();
    }

    // Conta os quartos direto do banco para atualizar o painel visual e o gráfico
    private void updateOccupancyCounter() {
        try {
            List<Room> rooms = roomDAO.list();

            // Teu filtro original inteligente por status do Quarto
            long available = rooms.stream().filter(r -> "Available".equalsIgnoreCase(r.getStatus())).count();
            long occupied = rooms.stream().filter(r -> "Occupied".equalsIgnoreCase(r.getStatus())).count();

            // 1. Atualiza as Labels de texto que tu já tinhas
            lblAvailableRooms.setText("Available Rooms: " + available);
            lblOccupiedRooms.setText("Occupied Rooms: " + occupied);

            // Se o hotel não tiver nenhum quarto cadastrado ainda, evita que o gráfico quebre
            if (rooms.isEmpty()) {
                available = 1; // Só para exibir a pizza vazia com estilo neutro
            }

            // 2. Cria as fatias da pizza com os teus contadores
            PieChart.Data sliceAvailable = new PieChart.Data("Available (" + available + ")", available);
            PieChart.Data sliceOccupied = new PieChart.Data("Occupied (" + occupied + ")", occupied);

            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    sliceAvailable,
                    sliceOccupied
            );

            // 3. Joga os dados dentro do componente gráfico da tela
            pieChartOccupancy.setData(pieChartData);

            // 4. MÁGICA VISUAL: Aplica as cores diretamente para bater com o teu CSS
            if (!rooms.isEmpty()) {
                sliceAvailable.getNode().setStyle("-fx-pie-color: #2E7D32;"); // Verde escuro para disponível
                sliceOccupied.getNode().setStyle("-fx-pie-color: #C62828;");  // Vermelho escuro para ocupado
            } else {
                sliceAvailable.setName("No rooms registered");
                sliceAvailable.getNode().setStyle("-fx-pie-color: #E0E0E0;"); // Cinza se estiver zerado
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar os dados do Dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void goToGuests() {
        MainApp.changeScreen("/fxml/guests.fxml");
    }

    @FXML
    public void goToRooms() {
        MainApp.changeScreen("/fxml/rooms.fxml");
    }

    @FXML
    public void goToReservations() {
        MainApp.changeScreen("/fxml/reservations.fxml");
    }
}