package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.RoomDAO;
import com.hotel.dao.RoomDAOImpl;
import com.hotel.model.Room;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RoomController {

    @FXML private TextField campoNumeroQuarto;
    @FXML private ComboBox<String> seletorTipoQuarto;
    @FXML private TextField campoValorDiaria;
    @FXML private ComboBox<String> seletorStatusQuarto;

    @FXML private TableView<Room> tabelaAcomodacoes;
    @FXML private TableColumn<Room, Integer> colunaCod;
    @FXML private TableColumn<Room, Integer> colunaNumero;
    @FXML private TableColumn<Room, String> colunaTipo;
    @FXML private TableColumn<Room, Double> colunaDiaria;
    @FXML private TableColumn<Room, String> colunaSituacao;

    private final RoomDAO repositorioQuartos = new RoomDAOImpl();

    @FXML
    public void initialize() {
        seletorTipoQuarto.setItems(FXCollections.observableArrayList("Single", "Double", "Luxury"));
        seletorStatusQuarto.setItems(FXCollections.observableArrayList("Available", "Occupied"));

        configurarColunas();
        recarregarTabela();

        tabelaAcomodacoes.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) preencherCampos(novo);
        });
    }

    private void configurarColunas() {
        colunaCod.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaNumero.setCellValueFactory(new PropertyValueFactory<>("number"));
        colunaTipo.setCellValueFactory(new PropertyValueFactory<>("type"));
        colunaDiaria.setCellValueFactory(new PropertyValueFactory<>("dailyRate"));
        colunaSituacao.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void preencherCampos(Room r) {
        campoNumeroQuarto.setText(String.valueOf(r.getNumber()));
        seletorTipoQuarto.setValue(r.getType());
        campoValorDiaria.setText(String.valueOf(r.getDailyRate()));
        seletorStatusQuarto.setValue(r.getStatus());
    }

    private void recarregarTabela() {
        tabelaAcomodacoes.setItems(FXCollections.observableArrayList(repositorioQuartos.list()));
    }

    @FXML
    public void handleSave() {
        if (campoNumeroQuarto.getText().isEmpty() || campoValorDiaria.getText().isEmpty()) return;

        Room selecionado = tabelaAcomodacoes.getSelectionModel().getSelectedItem();
        int num = Integer.parseInt(campoNumeroQuarto.getText());
        double valor = Double.parseDouble(campoValorDiaria.getText());

        if (selecionado == null) {
            repositorioQuartos.insert(new Room(num, seletorTipoQuarto.getValue(), valor, seletorStatusQuarto.getValue()));
        } else {
            selecionado.setNumber(num);
            selecionado.setType(seletorTipoQuarto.getValue());
            selecionado.setDailyRate(valor);
            selecionado.setStatus(seletorStatusQuarto.getValue());
            repositorioQuartos.update(selecionado);
        }
        limparFormulario();
        recarregarTabela();
    }

    @FXML
    public void handleDelete() {
        Room selecionado = tabelaAcomodacoes.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            repositorioQuartos.delete(selecionado.getId());
            limparFormulario();
            recarregarTabela();
        }
    }

    private void limparFormulario() {
        campoNumeroQuarto.clear();
        campoValorDiaria.clear();
        seletorTipoQuarto.setValue(null);
        seletorStatusQuarto.setValue(null);
        tabelaAcomodacoes.getSelectionModel().clearSelection();
    }

    @FXML public void handleBack() { MainApp.changeScreen("/fxml/dashboard.fxml"); }
}