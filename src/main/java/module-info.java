module com.example.sistemagestaocfp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // Permite a conexão com o banco de dados


    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;

    opens com.example.sistemagestaocfp to javafx.fxml;
    exports com.example.sistemagestaocfp;
}
