package com.isaiassystems.secuencial1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SequentialSearchController {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo de ejemplo
    int[] data = {3, 8, 1, 9, 4};

    @FXML
    private void onSearch() {

        // Español: Convertimos el texto ingresado a entero
        // English: Convert the input text to integer
        int target = Integer.parseInt(inputValue.getText());

        // Español: Búsqueda secuencial
        // English: Sequential search
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                resultLabel.setText("Encontrado en la posición: " + i);
                return;
            }
        }

        // Español: Si no se encuentra, mostramos mensaje
        // English: If not found, show message
        resultLabel.setText("No encontrado");
    }
}
