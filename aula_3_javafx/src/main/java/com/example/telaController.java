package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class telaController {

    @FXML
    private Button btnProcessar;

    @FXML
    private Label lblResultado;

    @FXML
    private TextField txtNome;

    @FXML
    void butonClicked(ActionEvent event) {
String nome = txtNome.getText();
        lblResultado.setText("Olá, " + nome + "!");
    }
}
