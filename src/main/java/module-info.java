module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires weka.stable;


    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
}