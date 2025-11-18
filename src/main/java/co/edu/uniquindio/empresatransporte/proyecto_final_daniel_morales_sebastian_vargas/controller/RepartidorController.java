package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.EstadoEnvio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Repartidor;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RepartidorController {

    @FXML private TextField txtId;
    @FXML private TextField txtZona;
    @FXML private TextField txtDisponibilidad;
    @FXML private TextField txtEstado;

    @FXML private TableView<Repartidor> tablaRepartidores;
    @FXML private TableColumn<Repartidor, String> colId;
    @FXML private TableColumn<Repartidor, String> colZona;
    @FXML private TableColumn<Repartidor, String> colDisp;
    @FXML private TableColumn<Repartidor, String> colEstado;
    @FXML private ComboBox<Envio> cmbEnvios;


    private final ObservableList<Envio> listaEnvios = ModelFactory.getInstance().getListaEnvios();


    private final ObservableList<Repartidor> listaRepartidores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        cmbEnvios.setItems(listaEnvios);
        cmbEnvios.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Envio item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getIdEnvio() + " - " + item.getEstado());
            }
        });
        cmbEnvios.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Envio item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getIdEnvio() + " - " + item.getEstado());
            }
        });


        colId.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().getIdRepatidor())
        );
        colZona.setCellValueFactory(
                c -> new SimpleStringProperty(String.valueOf(c.getValue().getZonaCobertura()))
        );
        colDisp.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().getDisponibilidad())
        );
        colEstado.setCellValueFactory(
                c -> new SimpleStringProperty(String.valueOf(c.getValue().isEstadoDisponibilidad()))
        );

        listaRepartidores.addAll(ModelFactory.getInstance().getListaRepartidores());

        tablaRepartidores.setItems(listaRepartidores);

        tablaRepartidores.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> mostrar(newVal)
        );
    }

    private void mostrar(Repartidor r) {
        if (r != null) {
            txtId.setText(r.getIdRepatidor());
            txtZona.setText(String.valueOf(r.getZonaCobertura()));
            txtDisponibilidad.setText(r.getDisponibilidad());
            txtEstado.setText(String.valueOf(r.isEstadoDisponibilidad()));
        }
    }

    @FXML
    private void agregar() {
        Repartidor r = new Repartidor(
                txtId.getText(),
                Integer.parseInt(txtZona.getText()),
                txtDisponibilidad.getText(),
                Boolean.parseBoolean(txtEstado.getText())
        );

        listaRepartidores.add(r);
        limpiar();
    }

    @FXML
    private void actualizar() {
        int index = tablaRepartidores.getSelectionModel().getSelectedIndex();
        if (index >= 0) {

            Repartidor r = new Repartidor(
                    txtId.getText(),
                    Integer.parseInt(txtZona.getText()),
                    txtDisponibilidad.getText(),
                    Boolean.parseBoolean(txtEstado.getText())
            );

            listaRepartidores.set(index, r);
            limpiar();
        }
    }

    @FXML
    private void eliminar() {
        Repartidor r = tablaRepartidores.getSelectionModel().getSelectedItem();
        if (r != null) {
            listaRepartidores.remove(r);
            limpiar();
        }
    }

    private void limpiar() {
        txtId.clear();
        txtZona.clear();
        txtDisponibilidad.clear();
        txtEstado.clear();
    }

    @FXML
    private void volverAlMenuAdmin(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/adminMenu.fxml"
            ));
            Parent root = loader.load();
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Panel de Administración");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void asignarEnvio() {
        Repartidor r = tablaRepartidores.getSelectionModel().getSelectedItem();
        Envio e = cmbEnvios.getSelectionModel().getSelectedItem();

        if (r != null && e != null) {
            r.setEnvioAsignado(e);
            e.setRepartidor(r);
            e.setEstado(EstadoEnvio.EN_RUTA);
            tablaRepartidores.refresh();
            cmbEnvios.setItems(null);
            cmbEnvios.setItems(listaEnvios);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Envío asignado correctamente.");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Selecciona repartidor y envío.");
            alert.showAndWait();
        }
    }

}
