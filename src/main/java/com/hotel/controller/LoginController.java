package com.hotel.controller;

import com.hotel.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    public void handleLogin() {
        String user = txtUser.getText();
        String password = txtPassword.getText();

        // Autenticação simples (requisito dos pontos adicionais!)
        if ("admin".equals(user) && "123".equals(password)) {
            lblError.setText("");
            // Quando funcionar, vai abrir o Dashboard
            MainApp.changeScreen("/fxml/dashboard.fxml");
        } else {
            lblError.setText("Usuário ou senha incorretos!");
        }
    }
}