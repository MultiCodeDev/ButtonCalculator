module com.multicodedev.buttoncalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.multicodedev.buttoncalculator to javafx.fxml;
    exports com.multicodedev.buttoncalculator;
}