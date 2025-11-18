package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class ConsultarEnviosController {

    @FXML private TableView<Envio> tablaEnvios;
    @FXML private TableColumn<Envio, String> colId;
    @FXML private TableColumn<Envio, Double> colPeso;
    @FXML private TableColumn<Envio, Double> colVolumen;
    @FXML private TableColumn<Envio, Double> colCosto;
    @FXML private TableColumn<Envio, String> colEstado;
    @FXML private TableColumn<Envio, String> colFecha;

    private final ModelFactory modelFactory = ModelFactory.getInstance();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idEnvio"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colVolumen.setCellValueFactory(new PropertyValueFactory<>("volumen"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoTexto"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaCreacion"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoEnvioTexto"));


        tablaEnvios.setItems(modelFactory.getListaEnvios());
    }

    @FXML
    private void volver(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/envio.fxml"
            ));
            Parent root = loader.load();

            Stage stage = (Stage) tablaEnvios.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Solicitud de Envío");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void rastrearEnvio(ActionEvent event) {
        try {
            Envio seleccionado = tablaEnvios.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("⚠ Debe seleccionar un envío de la lista.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/rastreoEnvio.fxml"
            ));

            Parent root = loader.load();

            RastreoEnvioController controller = loader.getController();
            controller.setEnvio(seleccionado);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Rastreo del Envío");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
