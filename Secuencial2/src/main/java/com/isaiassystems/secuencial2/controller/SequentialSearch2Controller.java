package com.isaiassystems.secuencial2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SequentialSearch2Controller {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo de ejemplo
    int[] data = {5, 12, 3, 18, 7, 10};

    @FXML
    private void onSearch() {
        // Español: Convertimos el valor ingresado.
        // English: Convert input to integer.
        int x = Integer.parseInt(inputValue.getText());

        int best = -1;

        // Español: Recorremos todo el arreglo buscando el mayor número menor a X.
        // English: Scan array searching the greatest number smaller than X.
        for (int num : data) {
            if (num < x && num > best) {
                best = num;
            }
        }

        if (best == -1) {
            resultLabel.setText("No existe un número menor a " + x);
        } else {
            resultLabel.setText("Mayor número menor a X: " + best);
        }
    }
}
