package com.hotel.controller;

import com.hotel.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {

    // Nomes alterados para diferenciar na v2
    @FXML private TextField campoUsuario;
    @FXML private PasswordField campoSenha;
    @FXML private Label labelMensagemErro;

    @FXML
    public void handleLogin() {
        String usuario = campoUsuario.getText();
        String senha = campoSenha.getText();

        // Lógica mantida, mas com estrutura de método separada
        if (autenticar(usuario, senha)) {
            labelMensagemErro.setText("");
            MainApp.changeScreen("/fxml/dashboard.fxml");
        } else {
            notificarFalha("Credenciais inválidas!");
        }
    }

    private boolean autenticar(String u, String s) {
        // Mantive a lógica simples ("admin"/"123") mas encapsulada
        return "admin".equals(u) && "123".equals(s);
    }

    private void notificarFalha(String mensagem) {
        labelMensagemErro.setText(mensagem);
        campoSenha.clear();
        campoSenha.requestFocus();
    }
}