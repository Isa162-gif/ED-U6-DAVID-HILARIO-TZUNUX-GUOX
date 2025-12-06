package com.isaiassystems.bin1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class BinarySearch1Controller {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo ORDENADO
    private final int[] data = {1, 3, 5, 7, 9, 11, 15};

    @FXML
    private void onSearch() {

        String input = inputValue.getText().trim();

        // VALIDACIÓN: Solo números (evita "1,2,3")
        // This validation avoids NumberFormatException
        if (!input.matches("\\d+")) {
            resultLabel.setText("❌ Ingrese SOLO un número entero válido.");
            return;
        }

        int target = Integer.parseInt(input);
        int low = 0;
        int high = data.length - 1;

        // Búsqueda binaria clásica
        // Classic binary search
        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == target) {
                resultLabel.setText("✔ Encontrado en la posición: " + mid);
                return;
            }

            if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        resultLabel.setText("❌ No encontrado");
    }
}
