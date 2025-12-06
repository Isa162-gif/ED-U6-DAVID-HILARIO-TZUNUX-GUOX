package com.isaiassystems.hash1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Hash1Controller {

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
            resultLabel.setText("❌ Ingresa solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        table[index] = value;

        resultLabel.setText("✔ Insertado en índice: " + index);
    }

    @FXML
    private void onSearch() {
        String text = searchInput.getText().trim();

        if (!text.matches("\\d+")) {
            resultLabel.setText("❌ Ingresa solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        if (table[index] != null && table[index] == value) {
            resultLabel.setText("✔ Encontrado en índice: " + index);
        } else {
            resultLabel.setText("❌ No encontrado.");
        }
    }
}
