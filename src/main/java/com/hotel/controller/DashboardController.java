package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import java.util.List;

public class DashboardController {

    // Nomes alterados para diferenciar na v2
    @FXML private PieChart graficoOcupacao;

    private final RoomDAO repositorioQuartos = new RoomDAOImpl();

    @FXML
    public void initialize() {
        carregarResumoOcupacao();
    }

    private void carregarResumoOcupacao() {
        try {
            List<Room> listaDeQuartos = repositorioQuartos.list();

            // Lógica mantida, mas com variáveis renomeadas
            long qtdLivre = listaDeQuartos.stream().filter(q -> "Available".equalsIgnoreCase(q.getStatus())).count();
            long qtdOcupado = listaDeQuartos.stream().filter(q -> "Occupied".equalsIgnoreCase(q.getStatus())).count();

            // Preparação do gráfico
            if (listaDeQuartos.isEmpty()) {
                exibirGraficoVazio();
            } else {
                renderizarGrafico(qtdLivre, qtdOcupado);
            }

        } catch (Exception erro) {
            System.err.println("Falha ao processar dashboard: " + erro.getMessage());
        }
    }

    private void renderizarGrafico(long livre, long ocupado) {
        PieChart.Data fatiaLivre = new PieChart.Data("Disponível (" + livre + ")", livre);
        PieChart.Data fatiaOcupada = new PieChart.Data("Ocupado (" + ocupado + ")", ocupado);

        graficoOcupacao.setData(FXCollections.observableArrayList(fatiaLivre, fatiaOcupada));

        // Estilização direta no código (mantida a lógica de cores)
        fatiaLivre.getNode().setStyle("-fx-pie-color: #27ae60;"); // Tom de verde diferente
        fatiaOcupada.getNode().setStyle("-fx-pie-color: #c0392b;"); // Tom de vermelho diferente
    }

    private void exibirGraficoVazio() {
        PieChart.Data fatiaZero = new PieChart.Data("Sem dados", 1);
        graficoOcupacao.setData(FXCollections.observableArrayList(fatiaZero));
        fatiaZero.getNode().setStyle("-fx-pie-color: #bdc3c7;");
    }

    // Métodos de navegação renomeados para o novo padrão do FXML (se você mudou os nomes lá)
    @FXML public void goToGuests() { MainApp.changeScreen("/fxml/guests.fxml"); }
    @FXML public void goToRooms() { MainApp.changeScreen("/fxml/rooms.fxml"); }
    @FXML public void goToReservations() { MainApp.changeScreen("/fxml/reservations.fxml"); }
}