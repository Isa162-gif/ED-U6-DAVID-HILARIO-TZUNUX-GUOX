package com.isaiassystems.secuencial3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SequentialSearch3Controller {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo de ejemplo
    int[] data = {2, 4, 2, 8, 3, 2, 9};

    @FXML
    private void onSearch() {
        // Español: Convertimos el texto ingresado a número.
        // English: Convert input text to integer.
        int target = Integer.parseInt(inputValue.getText());

        int count = 0;

        // Español: Recorremos el arreglo contando coincidencias.
        // English: Loop through array counting matches.
        for (int num : data) {
            if (num == target) {
                count++;
            }
        }

        resultLabel.setText("Ocurrencias encontradas: " + count);
    }
}
