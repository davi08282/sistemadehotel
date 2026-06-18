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
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.FileOutputStream;
import java.io.File;
import java.awt.Desktop;
import java.time.LocalDate;

public class ReservationController {

    @FXML private TextField txtGuestId;
    @FXML private TextField txtRoomId;
    @FXML private DatePicker dpCheckIn;
    @FXML private DatePicker dpCheckOut;
    @FXML private Label lblStatusMessage;
    @FXML private Button btnPrintReceipt; // Vinculado ao botão do FXML

    @FXML private TableView<Reservation> tableReservations;
    @FXML private TableColumn<Reservation, Integer> colId;
    @FXML private TableColumn<Reservation, String> colGuest;
    @FXML private TableColumn<Reservation, Integer> colRoom;
    @FXML private TableColumn<Reservation, LocalDate> colCheckIn;
    @FXML private TableColumn<Reservation, LocalDate> colCheckOut;
    @FXML private TableColumn<Reservation, Double> colTotal;

    private final ReservationService reservationService = new ReservationService();
    private final GuestDAO guestDAO = new GuestDAOImpl();
    private final RoomDAO roomDAO = new RoomDAOImpl();

    private ObservableList<Reservation> reservationList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCheckIn.setCellValueFactory(new PropertyValueFactory<>("checkIn"));
        colCheckOut.setCellValueFactory(new PropertyValueFactory<>("checkOut"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        // Configuração especial para extrair o nome do Hóspede e o número do Quarto na tabela
        colGuest.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getGuest().getName()));
        colRoom.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getRoom().getNumber()).asObject());

        dpCheckIn.setValue(LocalDate.now()); // Sugere a data de hoje por padrão

        // MELHORIA: Bloqueia a seleção de datas passadas nos calendários
        configurarBloqueioDeDatas();

        refreshTable();

        // Se clicar em uma reserva existente, popula os campos para facilitar o check-out
        tableReservations.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtGuestId.setText(String.valueOf(newSelection.getGuest().getId()));
                txtRoomId.setText(String.valueOf(newSelection.getRoom().getId()));
                dpCheckIn.setValue(newSelection.getCheckIn());
                dpCheckOut.setValue(LocalDate.now()); // Sugere a data de hoje para saída
            }
        });
    }

    // Método auxiliar para travar os seletores de data para não aceitarem dias passados
    private void configurarBloqueioDeDatas() {
        dpCheckIn.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #EEEEEE;"); // Deixa cinza clarinho
                }
            }
        });

        dpCheckOut.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #EEEEEE;");
                }
            }
        });
    }

    private void refreshTable() {
        reservationList.clear();
        reservationList.addAll(reservationService.listAllReservations());
        tableReservations.setItems(reservationList);
    }

    @FXML
    public void handleCheckIn() {
        try {
            lblStatusMessage.setText("");

            if (txtGuestId.getText().isEmpty() || txtRoomId.getText().isEmpty()) {
                lblStatusMessage.setStyle("-fx-text-fill: red;");
                lblStatusMessage.setText("Erro: Preencha os campos!");
                return;
            }

            int guestId = Integer.parseInt(txtGuestId.getText());
            int roomInput = Integer.parseInt(txtRoomId.getText());
            LocalDate checkInDate = dpCheckIn.getValue();

            System.out.println("=== TESTE DE CHECK-IN ===");
            System.out.println("Digitado Guest ID: " + guestId);
            System.out.println("Digitado Room ID/Number: " + roomInput);

            Guest guest = guestDAO.findById(guestId);
            Room room = roomDAO.findById(roomInput);

            System.out.println("Objeto Guest vindo do banco: " + (guest != null ? guest.getName() : "NULO"));
            System.out.println("Objeto Room vindo do banco: " + (room != null ? "Número: " + room.getNumber() + ", ID real: " + room.getId() : "NULO"));
            System.out.println("=========================");

            if (guest == null) {
                lblStatusMessage.setStyle("-fx-text-fill: red;");
                lblStatusMessage.setText("Erro: Hóspede não encontrado!");
                return;
            }

            if (room == null) {
                lblStatusMessage.setStyle("-fx-text-fill: red;");
                lblStatusMessage.setText("Erro: Quarto não encontrado!");
                return;
            }

            Reservation res = new Reservation(guest, room, checkInDate, null, 0.0);
            reservationService.performCheckIn(res);

            lblStatusMessage.setStyle("-fx-text-fill: green;");
            lblStatusMessage.setText("Check-In realizado com sucesso!");
            clearFields();
            refreshTable();

        } catch (Exception e) {
            lblStatusMessage.setStyle("-fx-text-fill: red;");
            lblStatusMessage.setText("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void handleCheckOut() {
        try {
            lblStatusMessage.setText("");
            Reservation selected = tableReservations.getSelectionModel().getSelectedItem();

            if (selected == null) {
                lblStatusMessage.setStyle("-fx-text-fill: red;");
                lblStatusMessage.setText("Selecione uma reserva ativa na tabela para fazer Check-Out.");
                return;
            }

            LocalDate checkOutDate = dpCheckOut.getValue();
            if (checkOutDate == null) {
                checkOutDate = LocalDate.now();
            }

            reservationService.performCheckOut(selected.getId(), checkOutDate);

            lblStatusMessage.setStyle("-fx-text-fill: green;");
            lblStatusMessage.setText("Check-Out finalizado! Quarto liberado e diárias calculadas.");
            clearFields();
            refreshTable();

        } catch (Exception e) {
            lblStatusMessage.setStyle("-fx-text-fill: red;");
            lblStatusMessage.setText(e.getMessage());
        }
    }

    /* FUNCIONALIDADE EXTRA: IMPRIMIR RECIBO EM PDF */
    @FXML
    public void handlePrintReceipt() {
        com.hotel.model.Reservation selected = tableReservations.getSelectionModel().getSelectedItem();

        if (selected == null) {
            lblStatusMessage.setText("Please, select a reservation from the table first!");
            lblStatusMessage.setStyle("-fx-text-fill: #dc3545; -fx-font-weight: bold;");
            return;
        }

        String fileName = "Receipt_Reservation_" + selected.getId() + ".pdf";

        // USANDO O CAMINHO COMPLETO PARA SUMIR O VERMELHO
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();

        try {
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(fileName));
            document.open();

            // Definições de Estilo de Fonte com caminho completo
            com.itextpdf.text.Font titleFont = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.HELVETICA_BOLD, 20, com.itextpdf.text.BaseColor.DARK_GRAY);
            com.itextpdf.text.Font normalFont = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.HELVETICA, 12, com.itextpdf.text.BaseColor.BLACK);
            com.itextpdf.text.Font boldFont = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.HELVETICA_BOLD, 12, com.itextpdf.text.BaseColor.BLACK);
            com.itextpdf.text.Font totalFont = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.HELVETICA_BOLD, 14, new com.itextpdf.text.BaseColor(46, 125, 50)); // Verde Esmeralda

            // Cabeçalho
            document.add(new com.itextpdf.text.Paragraph("HOTEL MANAGEMENT SYSTEM - INVOICE RECEIPT", titleFont));
            document.add(new com.itextpdf.text.Paragraph("----------------------------------------------------------------------------------"));
            document.add(new com.itextpdf.text.Paragraph("\n"));

            // Dados Extraídos
            document.add(new com.itextpdf.text.Paragraph("Reservation ID: " + selected.getId(), boldFont));
            document.add(new com.itextpdf.text.Paragraph("Guest Name: " + selected.getGuest().getName() + " (ID: " + selected.getGuest().getId() + ")", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Room Number: " + selected.getRoom().getNumber() + " (Type: " + selected.getRoom().getType() + ")", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Check-In Date: " + selected.getCheckIn(), normalFont));

            // Se o check-out ainda não foi feito no banco, mostra a data atual escolhida na tela
            java.time.LocalDate checkoutToShow = selected.getCheckOut() != null ? selected.getCheckOut() : dpCheckOut.getValue();
            document.add(new com.itextpdf.text.Paragraph("Check-Out Date: " + (checkoutToShow != null ? checkoutToShow : "Not finalized"), normalFont));

            document.add(new com.itextpdf.text.Paragraph("\n----------------------------------------------------------------------------------"));

            // Valor Total
            document.add(new com.itextpdf.text.Paragraph("TOTAL AMOUNT PAID: $" + selected.getTotalAmount(), totalFont));

            document.add(new com.itextpdf.text.Paragraph("\n\nThank you for your stay! Have a safe trip back."));
            document.close();

            lblStatusMessage.setText("Receipt PDF generated successfully!");
            lblStatusMessage.setStyle("-fx-text-fill: #2E7D32; -fx-font-weight: bold;");

            // Abre o PDF automaticamente
            java.io.File file = new java.io.File(fileName);
            if (file.exists() && java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(file);
            }

        } catch (Exception e) {
            e.printStackTrace();
            lblStatusMessage.setText("Error generating PDF receipt.");
            lblStatusMessage.setStyle("-fx-text-fill: #dc3545; -fx-font-weight: bold;");
        }
    }

    @FXML
    public void handleBack() {
        MainApp.changeScreen("/fxml/dashboard.fxml");
    }

    private void clearFields() {
        txtGuestId.clear();
        txtRoomId.clear();
        dpCheckIn.setValue(LocalDate.now());
        dpCheckOut.setValue(null);
        tableReservations.getSelectionModel().clearSelection();
    }
}