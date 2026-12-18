package org.example.finalproj;

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.animation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AnalyticsScene {

    @FXML
    PieChart expensePieChart;
    @FXML
    Button lyltbt;

    @FXML
    public void initialize() {
        updateExpenseChart();

        expensePieChart.setAnimated(true);

        expensePieChart.setScaleX(0.2);
        expensePieChart.setScaleY(0.2);
        expensePieChart.setOpacity(0);


        ScaleTransition scale = new ScaleTransition(Duration.millis(600), expensePieChart);
        scale.setToX(1.0);
        scale.setToY(1.0);
        scale.setInterpolator(Interpolator.EASE_OUT);

        FadeTransition fade = new FadeTransition(Duration.millis(600), expensePieChart);
        fade.setToValue(1.0);
        ParallelTransition animation = new ParallelTransition(scale, fade);
        animation.play();

    }

    public void updateExpenseChart() {
        Map<String, Double> categoryTot = new HashMap<>();

        for(Operation op : OperationStorage.OPERATIONS) {
            if (op.getType().equals(Operation.Type.EXPENSE)) {
                String category = op.getTitle();
                Double ammount = op.getAmmount();

                categoryTot.put(category, categoryTot.getOrDefault(category, 0.0) + ammount);
            }
        }

        ObservableList<PieChart.Data> PieChartData = FXCollections.observableArrayList();

        for (Map.Entry<String, Double> entry : categoryTot.entrySet()) {
            String label = entry.getKey() + "(" + entry.getValue() + ")";
            PieChartData.add(new PieChart.Data(label, entry.getValue()));
        }

        expensePieChart.setData(PieChartData);
        expensePieChart.setTitle("Аналитика расходов");
    }

    @FXML
    public void BackScene(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Rasxod-view.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene((new Scene(root)));
        stage.show();
        stage.centerOnScreen();
    }



















}

