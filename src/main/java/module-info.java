module com.example.simulacionpruebaa {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    exports com.example.simulacionpruebaa;
    opens com.example.simulacionpruebaa.controladores to javafx.fxml;
    opens com.example.simulacionpruebaa.modelos to javafx.base;
}
