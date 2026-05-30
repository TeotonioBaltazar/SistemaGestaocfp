module com.example.sistemagestaocfp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.sistemagestaocfp to javafx.fxml;
    exports com.example.sistemagestaocfp;
}