package org.example.finalproj;

import javafx.beans.Observable;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;




public class OperationStorage {
    public static final ObservableList<Operation> OPERATIONS = FXCollections.observableArrayList();



    private static final Path FILE_PATH = Paths.get("operations.txt");

    static {
        loadFromFile();
    }

    public static void addOperation(Operation op) {
        OPERATIONS.add(op);
        saveToFile();
    }

    public static void removeOperation(Operation op) {
        OPERATIONS.remove(op);
        saveToFile();
    }

    private static void saveToFile() {
        List<String> lines = OPERATIONS.stream().map(Operation::toFileString).collect(Collectors.toList());

        try {
            Files.write(FILE_PATH, lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadFromFile() {
        if(!Files.exists(FILE_PATH)) return;
        try {
            List<String> lines = Files.readAllLines(FILE_PATH);
            for (String line : lines) {
                if(!line.trim().isEmpty()) {
                    OPERATIONS.add(Operation.fromFileString(line));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static double getBal() {
        double balance = 0;
        for (Operation op : OPERATIONS) {
            if (op.getType() == Operation.Type.INCOME) {
                balance += op.getAmmount();
            } else {
                balance -= op.getAmmount();
            }
        }
        return balance;
    }

}
