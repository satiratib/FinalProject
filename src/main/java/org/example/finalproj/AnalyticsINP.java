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

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AnalyticsINP {
    @FXML
    public void BackINP(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Doxod-view.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene((new Scene(root)));
        stage.show();
        stage.centerOnScreen();
    }

    @FXML
    PieChart incomePieChart;
    @FXML
    Button lyltbtl;

    @FXML
    public void initialize() {
        updateINCOMEChart();

        incomePieChart.setAnimated(true);

        incomePieChart.setScaleX(0.2);
        incomePieChart.setScaleY(0.2);
        incomePieChart.setOpacity(0);


        ScaleTransition scale = new ScaleTransition(Duration.millis(600), incomePieChart);
        scale.setToX(1.0);
        scale.setToY(1.0);
        scale.setInterpolator(Interpolator.EASE_OUT);

        FadeTransition fade = new FadeTransition(Duration.millis(600), incomePieChart);
        fade.setToValue(1.0);
        ParallelTransition animation = new ParallelTransition(scale, fade);
        animation.play();
    }

    public void updateINCOMEChart() {
        Map<String, Double> categoryTotal = new HashMap<>();

        for(Operation op : OperationStorage.OPERATIONS) {
            if (op.getType().equals(Operation.Type.INCOME)) {
                String category1 = op.getTitle();
                Double ammount1 = op.getAmmount();

                categoryTotal.put(category1, categoryTotal.getOrDefault(category1, 0.0) + ammount1);
            }
        }

        ObservableList<PieChart.Data> PieChartData = FXCollections.observableArrayList();

        for (Map.Entry<String, Double> entry : categoryTotal.entrySet()) {
            String label = entry.getKey() + "(" + entry.getValue() + ")";
            PieChartData.add(new PieChart.Data(label, entry.getValue()));
        }

        incomePieChart.setData(PieChartData);
        incomePieChart.setTitle("Аналитика доходов");
    }
























}
