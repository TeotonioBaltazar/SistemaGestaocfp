module com.example.sistemagestaocfp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemagestaocfp to javafx.fxml;
    exports com.example.sistemagestaocfp;
}