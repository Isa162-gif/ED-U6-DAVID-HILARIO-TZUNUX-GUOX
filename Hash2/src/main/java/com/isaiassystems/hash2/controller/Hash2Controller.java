package com.isaiassystems.hash2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Hash2Controller {

    @FXML private TextField insertInput;
    @FXML private TextField searchInput;
    @FXML private Label resultLabel;

    private final Integer[] table = new Integer[10];

    private int hash(int value) {
        return value % table.length;
    }

    @FXML
    private void onInsert() {
        String text = insertInput.getText().trim();
        if (!text.matches("\\d+")) {
            resultLabel.setText("❌ Ingrese solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        // Linear probing
        for (int i = 0; i < table.length; i++) {
            int newIndex = (index + i) % table.length;
            if (table[newIndex] == null) {
                table[newIndex] = value;
                resultLabel.setText("✔ Insertado en índice: " + newIndex);
                return;
            }
        }

        resultLabel.setText("❌ La tabla está llena.");
    }

    @FXML
    private void onSearch() {
        String text = searchInput.getText().trim();
        if (!text.matches("\\d+")) {
            resultLabel.setText("❌ Ingrese solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        for (int i = 0; i < table.length; i++) {
            int newIndex = (index + i) % table.length;

            if (table[newIndex] == null) {
                resultLabel.setText("❌ No encontrado.");
                return;
            }

            if (table[newIndex] == value) {
                resultLabel.setText("✔ Encontrado en índice: " + newIndex);
                return;
            }
        }

        resultLabel.setText("❌ No encontrado.");
    }
}
