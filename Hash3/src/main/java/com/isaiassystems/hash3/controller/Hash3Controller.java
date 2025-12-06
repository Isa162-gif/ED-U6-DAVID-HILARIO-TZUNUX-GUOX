package com.isaiassystems.hash3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.LinkedList;

public class Hash3Controller {

    @FXML private TextField insertInput;
    @FXML private TextField searchInput;
    @FXML private Label resultLabel;

    private final LinkedList<Integer>[] table = new LinkedList[10];

    public Hash3Controller() {
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(int value) {
        return value % table.length;
    }

    @FXML
    private void onInsert() {
        String text = insertInput.getText().trim();
        if (!text.matches("\\d+")) {
            resultLabel.setText("❌ Solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        table[index].add(value);

        resultLabel.setText("✔ Insertado en lista del índice: " + index);
    }

    @FXML
    private void onSearch() {
        String text = searchInput.getText().trim();
        if (!text.matches("\\d+")) {
            resultLabel.setText("❌ Solo números.");
            return;
        }

        int value = Integer.parseInt(text);
        int index = hash(value);

        if (table[index].contains(value)) {
            resultLabel.setText("✔ Encontrado en índice " + index + " dentro de la lista.");
        } else {
            resultLabel.setText("❌ No encontrado.");
        }
    }
}
