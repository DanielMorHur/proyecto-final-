package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdminMenuController {

    @FXML
    private void abrirUsuarios(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/usuario.fxml", event);
    }

    @FXML
    private void abrirRepartidores(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/repartidores.fxml", event);
    }

    @FXML
    private void abrirEstadisticas(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/estadisticas.fxml", event);
    }


    private void cargarVista(String ruta, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
