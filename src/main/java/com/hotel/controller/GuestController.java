package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.GuestDAO;
import com.hotel.dao.GuestDAOImpl;
import com.hotel.model.Guest;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList; // IMPORTANTE
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class GuestController {

    @FXML private TextField txtString; // Controla o campo Name
    @FXML private TextField txtCpf;
    @FXML private TextField txtPhone;
    @FXML private TextField txtEmail;
    @FXML private TextField txtSearch; // Nova barra de pesquisa vinculada ao FXML

    @FXML private TableView<Guest> tableGuests;
    @FXML private TableColumn<Guest, Integer> colId;
    @FXML private TableColumn<Guest, String> colName;
    @FXML private TableColumn<Guest, String> colCpf;
    @FXML private TableColumn<Guest, String> colPhone;
    @FXML private TableColumn<Guest, String> colEmail;

    private final GuestDAO guestDAO = new GuestDAOImpl();
    private ObservableList<Guest> guestList = FXCollections.observableArrayList();
    private FilteredList<Guest> filteredList; // Lista especial que lida com o filtro

    @FXML
    public void initialize() {
        // Vincula as colunas da tabela com as variáveis da nossa classe Guest
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        // 1. Inicializa a filteredList apontando para a lista principal (mostrando true = todo mundo)
        filteredList = new FilteredList<>(guestList, p -> true);

        // 2. Cria o ouvinte (Listener) na barra de pesquisa para filtrar em tempo real
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(guest -> {
                // Se a barra estiver vazia ou nula, exibe todos os hóspedes
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                // Filtra combinando por Nome ou por CPF (assim fica ainda mais completo!)
                if (guest.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (guest.getCpf() != null && guest.getCpf().contains(lowerCaseFilter)) {
                    return true;
                }

                return false; // Esconde o registro se não bater com a busca
            });
        });

        refreshTable();

        // Quando o usuário clicar em uma linha da tabela, preenche os campos de texto para edição!
        tableGuests.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtString.setText(newSelection.getName());
                txtCpf.setText(newSelection.getCpf());
                txtPhone.setText(newSelection.getPhone());
                txtEmail.setText(newSelection.getEmail());
            }
        });
    }

    private void refreshTable() {
        guestList.clear();
        guestList.addAll(guestDAO.list());
        // 3. IMPORTANTÍSSIMO: Passamos a filteredList para a tabela em vez da guestList pura
        tableGuests.setItems(filteredList);
    }

    @FXML
    public void handleSave() {
        String name = txtString.getText();
        String cpf = txtCpf.getText();
        String phone = txtPhone.getText();
        String email = txtEmail.getText();

        if (name.isEmpty() || cpf.isEmpty()) return;

        Guest selected = tableGuests.getSelectionModel().getSelectedItem();

        if (selected == null) {
            // Se não tem ninguém selecionado, insere um novo
            Guest newGuest = new Guest(name, cpf, phone, email);
            guestDAO.insert(newGuest);
        } else {
            // Se clicou em alguém, atualiza o existente
            selected.setName(name);
            selected.setCpf(cpf);
            selected.setPhone(phone);
            selected.setEmail(email);
            guestDAO.update(selected);
        }

        clearFields();
        refreshTable();
    }

    @FXML
    public void handleDelete() {
        Guest selected = tableGuests.getSelectionModel().getSelectedItem();
        if (selected != null) {
            guestDAO.delete(selected.getId());
            clearFields();
            refreshTable();
        }
    }

    @FXML
    public void handleBack() {
        MainApp.changeScreen("/fxml/dashboard.fxml");
    }

    private void clearFields() {
        txtString.clear();
        txtCpf.clear();
        txtPhone.clear();
        txtEmail.clear();
        tableGuests.getSelectionModel().clearSelection();
    }
}