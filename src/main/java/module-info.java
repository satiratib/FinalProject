module org.example.finalproj {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.finalproj to javafx.fxml;
    exports org.example.finalproj;
}