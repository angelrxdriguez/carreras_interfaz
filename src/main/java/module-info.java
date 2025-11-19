module com.carreras_interfaz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.carreras_interfaz to javafx.fxml;
    exports com.carreras_interfaz;
}