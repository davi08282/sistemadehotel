package com.hotel.controller;

import com.hotel.MainApp;
import com.hotel.dao.GuestDAO;
import com.hotel.dao.GuestDAOImpl;
import com.hotel.model.Guest;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class GuestController {

    // Nomes alterados para bater com o novo FXML
    @FXML private TextField campoNomeCliente;
    @FXML private TextField campoDocumentoCpf;
    @FXML private TextField campoTelefoneContato;
    @FXML private TextField campoEmailPessoal;
    @FXML private TextField campoBuscaRapida;

    @FXML private TableView<Guest> tabelaDadosHospedes;
    @FXML private TableColumn<Guest, Integer> colunaIdentificador;
    @FXML private TableColumn<Guest, String> colunaNomeCliente;
    @FXML private TableColumn<Guest, String> colunaCpfCliente;
    @FXML private TableColumn<Guest, String> colunaContato;
    @FXML private TableColumn<Guest, String> colunaEmail;

    private final GuestDAO repositorioHospede = new GuestDAOImpl();
    private final ObservableList<Guest> listaBaseHospedes = FXCollections.observableArrayList();
    private FilteredList<Guest> listaFiltrada;

    @FXML
    public void initialize() {
        configurarColunasTabela();

        listaFiltrada = new FilteredList<>(listaBaseHospedes, p -> true);

        // Lógica de filtro mantida, mas renomeada
        campoBuscaRapida.textProperty().addListener((obs, antigo, novo) -> {
            listaFiltrada.setPredicate(hospede -> {
                if (novo == null || novo.isEmpty()) return true;
                String busca = novo.toLowerCase();
                return hospede.getName().toLowerCase().contains(busca) ||
                        (hospede.getCpf() != null && hospede.getCpf().contains(busca));
            });
        });

        atualizarTabela();

        // Listener de seleção na tabela
        tabelaDadosHospedes.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) preencherCampos(novo);
        });
    }

    private void configurarColunasTabela() {
        colunaIdentificador.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaNomeCliente.setCellValueFactory(new PropertyValueFactory<>("name"));
        colunaCpfCliente.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colunaContato.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colunaEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
    }

    private void preencherCampos(Guest h) {
        campoNomeCliente.setText(h.getName());
        campoDocumentoCpf.setText(h.getCpf());
        campoTelefoneContato.setText(h.getPhone());
        campoEmailPessoal.setText(h.getEmail());
    }

    private void atualizarTabela() {
        listaBaseHospedes.setAll(repositorioHospede.list());
        tabelaDadosHospedes.setItems(listaFiltrada);
    }

    @FXML
    public void handleSave() {
        if (campoNomeCliente.getText().isEmpty() || campoDocumentoCpf.getText().isEmpty()) return;

        Guest selecionado = tabelaDadosHospedes.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            repositorioHospede.insert(new Guest(campoNomeCliente.getText(), campoDocumentoCpf.getText(),
                    campoTelefoneContato.getText(), campoEmailPessoal.getText()));
        } else {
            selecionado.setName(campoNomeCliente.getText());
            selecionado.setCpf(campoDocumentoCpf.getText());
            selecionado.setPhone(campoTelefoneContato.getText());
            selecionado.setEmail(campoEmailPessoal.getText());
            repositorioHospede.update(selecionado);
        }
        limparCampos();
        atualizarTabela();
    }

    @FXML
    public void handleDelete() {
        Guest selecionado = tabelaDadosHospedes.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            repositorioHospede.delete(selecionado.getId());
            limparCampos();
            atualizarTabela();
        }
    }

    @FXML
    public void handleBack() {
        MainApp.changeScreen("/fxml/dashboard.fxml");
    }

    private void limparCampos() {
        campoNomeCliente.clear();
        campoDocumentoCpf.clear();
        campoTelefoneContato.clear();
        campoEmailPessoal.clear();
        tabelaDadosHospedes.getSelectionModel().clearSelection();
    }
}