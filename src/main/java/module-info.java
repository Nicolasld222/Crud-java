module com.veterinaria.crudvet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.zaxxer.hikari;

    opens com.veterinaria.crudvet.ui to javafx.fxml;

    exports com.veterinaria.crudvet.ui;
    exports com.veterinaria.crudvet.Dao;
    exports com.veterinaria.crudvet.bd;
    exports com.veterinaria.crudvet.Modelo;
}