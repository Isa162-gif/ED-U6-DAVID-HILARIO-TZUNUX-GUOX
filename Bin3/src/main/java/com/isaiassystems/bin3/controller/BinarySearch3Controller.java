package com.isaiassystems.bin3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class BinarySearch3Controller {

    @FXML private TextField inputValue;
    @FXML private Label resultLabel;

    // Arreglo ordenado con valores repetidos
    private final int[] data = {1, 2, 2, 2, 3, 5, 5, 7};

    // Encuentra la primera aparición del número
    private int firstOccurrence(int target) {
        int low = 0, high = data.length - 1, ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == target) {
                ans = mid;
                high = mid - 1;  // seguir buscando a la izquierda
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    // Encuentra la última aparición del número
    private int lastOccurrence(int target) {
        int low = 0, high = data.length - 1, ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == target) {
                ans = mid;
                low = mid + 1;  // seguir buscando a la derecha
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    @FXML
    private void onSearch() {

        String input = inputValue.getText().trim();

        // Validación de entrada
        if (!input.matches("\\d+")) {
            resultLabel.setText("❌ Ingrese SOLO un número entero válido.");
            return;
        }

        int target = Integer.parseInt(input);

        int first = firstOccurrence(target);
        int last = lastOccurrence(target);

        if (first == -1) {
            resultLabel.setText("❌ El número no aparece en el arreglo.");
            return;
        }

        int count = last - first + 1;

        resultLabel.setText("✔ Aparece " + count + " veces en el arreglo.");
    }
}
