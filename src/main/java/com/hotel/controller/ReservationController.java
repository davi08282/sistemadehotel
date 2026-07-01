package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.GuestDAO;
import com.hotel.dao.GuestDAOImpl;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Guest;
import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.services.ReservationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class ReservationController {

    @FXML private TextField campoIdHospede, campoIdQuarto;
    @FXML private DatePicker dataEntrada, dataSaida;
    @FXML private Label labelMensagemStatus;

    @FXML private TableView<Reservation> tabelaReservas;
    @FXML private TableColumn<Reservation, Integer> colunaId;
    // Mapeamento das 6 colunas do seu FXML
    @FXML private TableColumn<Reservation, String> colunaHospede, colunaQuarto, colunaEntrada, colunaSaida, colunaTotal;

    private final ReservationService servicoReserva = new ReservationService();
    private final GuestDAO repositorioHospede = new GuestDAOImpl();
    private final RoomDAO repositorioQuarto = new RoomDAOImpl();

    @FXML
    public void initialize() {
        configurarColunas();
        carregarTabela();
        dataEntrada.setValue(LocalDate.now());
    }

    private void configurarColunas() {
        colunaId.setCellValueFactory(new PropertyValueFactory<>("id"));

        colunaHospede.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGuest() != null ? data.getValue().getGuest().getName() : "-"));

        colunaQuarto.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRoom() != null ? String.valueOf(data.getValue().getRoom().getNumber()) : "-"));

        colunaEntrada.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCheckIn() != null ? data.getValue().getCheckIn().toString() : "-"));

        colunaSaida.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCheckOut() != null ? data.getValue().getCheckOut().toString() : "Aberta"));

        colunaTotal.setCellValueFactory(data ->
                new SimpleStringProperty("R$ " + String.format("%.2f", data.getValue().getTotalAmount())));
    }

    public void carregarTabela() {
        tabelaReservas.setItems(FXCollections.observableArrayList(servicoReserva.listAllReservations()));
    }

    @FXML
    public void handleCheckIn() {
        try {
            Guest h = repositorioHospede.findById(Integer.parseInt(campoIdHospede.getText()));
            Room q = repositorioQuarto.findById(Integer.parseInt(campoIdQuarto.getText()));
            if (h != null && q != null) {
                servicoReserva.performCheckIn(new Reservation(h, q, dataEntrada.getValue(), null, 0.0));
                carregarTabela();
                labelMensagemStatus.setText("Check-in realizado!");
            }
        } catch (Exception e) {
            labelMensagemStatus.setText("Erro ao salvar!");
        }
    }

    @FXML
    public void handleCheckOut() {
        Reservation sel = tabelaReservas.getSelectionModel().getSelectedItem();
        if (sel != null) {
            servicoReserva.performCheckOut(sel.getId(), LocalDate.now());
            carregarTabela();
        }
    }

    @FXML public void handleBack() { MainApp.changeScreen("/fxml/dashboard.fxml"); }
}