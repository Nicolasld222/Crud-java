package com.veterinaria.crudvet.ui;



import com.veterinaria.crudvet.Dao.PacienteDao;
import com.veterinaria.crudvet.Modelo.Paciente;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

public class MainApp extends Application {

    private final PacienteDao dao = new PacienteDao();
    private final ObservableList<Paciente> data = FXCollections.observableArrayList();
    private TableView<Paciente> table;
    private Label mensaje;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Veterinaria - Pacientes");

        table = new TableView<>();
        TableColumn<Paciente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().id()));
        TableColumn<Paciente, String> colTipo = new TableColumn<>("Tipo Animal");
        colTipo.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().tipoAnimal()));
        TableColumn<Paciente, String> colDueno = new TableColumn<>("Nombre Dueño");
        colDueno.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().nombreDueno()));

        table.getColumns().addAll(colId, colTipo, colDueno);
        table.setItems(data);

        TextField tfTipo = new TextField();
        tfTipo.setPromptText("Tipo de animal");
        TextField tfDueno = new TextField();
        tfDueno.setPromptText("Nombre del dueño");

        Button btnCrear = new Button("Crear");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        mensaje = new Label();

        HBox form = new HBox(8, tfTipo, tfDueno, btnCrear, btnActualizar, btnEliminar);
        form.setPadding(new Insets(10));

        VBox root = new VBox(8, table, form, mensaje);
        root.setPadding(new Insets(10));

        refrescarTabla();

        btnCrear.setOnAction(e -> {
            try {
                String tipo = tfTipo.getText().strip();
                String dueno = tfDueno.getText().strip();
                if (tipo.isEmpty() || dueno.isEmpty()) {
                    mensaje.setText("Llena todos los campos.");
                    return;
                }
                dao.crear(new Paciente(0, tipo, dueno));
                refrescarTabla();
                tfTipo.clear();
                tfDueno.clear();
                mensaje.setText("Paciente creado.");
            } catch (SQLException ex) {
                mensaje.setText("Error: " + ex.getMessage());
            }
        });

        btnActualizar.setOnAction(e -> {
            Paciente sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) {
                mensaje.setText("Selecciona un paciente.");
                return;
            }
            try {
                String tipo = tfTipo.getText().strip();
                String dueno = tfDueno.getText().strip();
                if (tipo.isEmpty() || dueno.isEmpty()) {
                    mensaje.setText("Llena todos los campos.");
                    return;
                }
                dao.actualizar(new Paciente(sel.id(), tipo, dueno));
                refrescarTabla();
                mensaje.setText("Actualizado.");
            } catch (SQLException ex) {
                mensaje.setText("Error: " + ex.getMessage());
            }
        });

        btnEliminar.setOnAction(e -> {
            Paciente sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) {
                mensaje.setText("Selecciona un paciente.");
                return;
            }
            try {
                dao.eliminar(sel.id());
                refrescarTabla();
                mensaje.setText("Eliminado.");
            } catch (SQLException ex) {
                mensaje.setText("Error: " + ex.getMessage());
            }
        });

        table.getSelectionModel().selectedItemProperty().addListener((obs, old, neu) -> {
            if (neu != null) {
                tfTipo.setText(neu.tipoAnimal());
                tfDueno.setText(neu.nombreDueno());
            }
        });

        primaryStage.setScene(new Scene(root, 600, 400));
        primaryStage.show();
    }

    private void refrescarTabla() {
        try {
            List<Paciente> lista = dao.listarTodos();
            data.setAll(lista);
        } catch (SQLException e) {
            mensaje.setText("No se pudo cargar: " + e.getMessage());
        }
    }
}