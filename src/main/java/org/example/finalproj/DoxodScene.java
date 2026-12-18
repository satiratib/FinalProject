package org.example.finalproj;

import javafx.application.Platform;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Comparator;

public class DoxodScene {
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField amountField;
    @FXML
    private TextField titleField;
    @FXML
    private Button addIncomes;
    @FXML
    private Label lastOperations;
    @FXML
    TableView<Operation> table;
    @FXML
    TableColumn<Operation, LocalDate> dateCol;
    @FXML
    TableColumn<Operation, String> titleCol;
    @FXML
    TableColumn<Operation, Double> amountCol;
    @FXML
    private Label balanceLbl;
    @FXML
    private Button deleteBtn;
    @FXML
    Button LYTINP;

    @FXML
    public void initialize() {
        datePicker.setValue((LocalDate.now()));

        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("ammount"));

        FilteredList<Operation> filtered = new FilteredList<>(
                OperationStorage.OPERATIONS,operation -> operation.getType() == Operation.Type.INCOME);

        SortedList<Operation> sorted = new SortedList<>(filtered);
        sorted.setComparator(Comparator.comparing(Operation::getDate).reversed());

        table.setItems(sorted);

        deleteBtn.visibleProperty().bind(table.getSelectionModel().selectedItemProperty().isNotNull());
        deleteBtn.managedProperty().bind(deleteBtn.visibleProperty());

        updateBalance();
        OperationStorage.OPERATIONS.addListener((javafx.collections.ListChangeListener<Operation>) c -> updateBalance());
    }

    private void updateBalance() {
        double balance = OperationStorage.getBal();
        balanceLbl.setText(String.format("Баланс: %.2f Р", balance));
    }

    @FXML
    private void addIncome() {
        if (titleField.getText().isEmpty() || amountField.getText().isEmpty()) return;

        try {
            double amount = Double.parseDouble(amountField.getText().replace(",", "."));

            OperationStorage.addOperation(
                    new Operation(Operation.Type.INCOME, titleField.getText(), amount, datePicker.getValue())
            );
        } catch (NumberFormatException e) {
            amountField.setStyle("-fx-border-color: red;");
        }
    }

    @FXML
    private void deleteOP() {
        Operation selected = table.getSelectionModel().getSelectedItem();
        if(selected != null) {
            OperationStorage.removeOperation(selected);
        }
    }

    @FXML
    private void MainMenu(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene((new Scene(root)));
        stage.show();
        stage.centerOnScreen();
    }

    @FXML
    public void LYTin(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Analytics-viewINP.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        scene.getStylesheets().add(HelloApplication.class.getResource("style.css").toExternalForm());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
        stage.centerOnScreen();
    }



}
