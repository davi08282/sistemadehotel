package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class RoomController {

    @FXML private TextField txtNumber;
    @FXML private ComboBox<String> cbType; // Mudado para ComboBox
    @FXML private TextField txtDailyRate;
    @FXML private ComboBox<String> cbStatus; // Mudado para ComboBox

    @FXML private TableView<Room> tableRooms;
    @FXML private TableColumn<Room, Integer> colId;
    @FXML private TableColumn<Room, Integer> colNumber;
    @FXML private TableColumn<Room, String> colType;
    @FXML private TableColumn<Room, Double> colDailyRate;
    @FXML private TableColumn<Room, String> colStatus;

    private final RoomDAO roomDAO = new RoomDAOImpl();
    private ObservableList<Room> roomList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Inicializa as opções fixas dos ComboBoxes conforme o enunciado do sor
        cbType.setItems(FXCollections.observableArrayList("Single", "Double", "Luxury"));
        cbStatus.setItems(FXCollections.observableArrayList("Available", "Occupied"));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNumber.setCellValueFactory(new PropertyValueFactory<>("number"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colDailyRate.setCellValueFactory(new PropertyValueFactory<>("dailyRate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        refreshTable();

        // Joga os dados da tabela nos campos se clicar em uma linha
        tableRooms.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNumber.setText(String.valueOf(newSelection.getNumber()));
                cbType.setValue(newSelection.getType()); // Seleciona no ComboBox
                txtDailyRate.setText(String.valueOf(newSelection.getDailyRate()));
                cbStatus.setValue(newSelection.getStatus()); // Seleciona no ComboBox
            }
        });
    }

    private void refreshTable() {
        roomList.clear();
        roomList.addAll(roomDAO.list());
        tableRooms.setItems(roomList);
    }

    @FXML
    public void handleSave() {
        String numStr = txtNumber.getText();
        String type = cbType.getValue(); // Pega a seleção do ComboBox
        String rateStr = txtDailyRate.getText();
        String status = cbStatus.getValue(); // Pega a seleção do ComboBox

        // Valida se os campos obrigatórios estão preenchidos
        if (numStr.isEmpty() || rateStr.isEmpty() || type == null || status == null) return;

        int number = Integer.parseInt(numStr);
        double dailyRate = Double.parseDouble(rateStr);

        Room selected = tableRooms.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Room newRoom = new Room(number, type, dailyRate, status);
            roomDAO.insert(newRoom);
        } else {
            selected.setNumber(number);
            selected.setType(type);
            selected.setDailyRate(dailyRate);
            selected.setStatus(status);
            roomDAO.update(selected);
        }

        clearFields();
        refreshTable();
    }

    @FXML
    public void handleDelete() {
        Room selected = tableRooms.getSelectionModel().getSelectedItem();
        if (selected != null) {
            roomDAO.delete(selected.getId());
            clearFields();
            refreshTable();
        }
    }

    @FXML
    public void handleBack() {
        MainApp.changeScreen("/fxml/dashboard.fxml");
    }

    private void clearFields() {
        txtNumber.clear();
        cbType.setValue(null); // Limpa a seleção do ComboBox
        txtDailyRate.clear();
        cbStatus.setValue(null); // Limpa a seleção do ComboBox
        tableRooms.getSelectionModel().clearSelection();
    }
}