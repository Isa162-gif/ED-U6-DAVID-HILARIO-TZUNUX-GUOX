package com.isaiassystems.bin2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class BinarySearch2Controller {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo ORDENADO
    private final int[] data = {2, 4, 6, 8, 10, 12, 14};

    @FXML
    private void onSearch() {

        String input = inputValue.getText().trim();

        // Validación para evitar errores (solo números)
        if (!input.matches("\\d+")) {
            resultLabel.setText("❌ Ingrese SOLO un número entero válido.");
            return;
        }

        int target = Integer.parseInt(input);

        int low = 0, high = data.length - 1;
        int answer = -1;

        // Búsqueda binaria para encontrar el primer número >= target
        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] >= target) {
                answer = mid;
                high = mid - 1; // seguir buscando a la izquierda
            } else {
                low = mid + 1;
            }
        }

        if (answer == -1) {
            resultLabel.setText("❌ No existe número mayor o igual a " + target);
        } else {
            resultLabel.setText("✔ Primer número ≥ X: " + data[answer] + " (pos " + answer + ")");
        }
    }
}
