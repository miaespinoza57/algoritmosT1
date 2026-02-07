module com.example.primeralgoritmos {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.primeralgoritmos to javafx.fxml;
    exports com.example.primeralgoritmos;
}