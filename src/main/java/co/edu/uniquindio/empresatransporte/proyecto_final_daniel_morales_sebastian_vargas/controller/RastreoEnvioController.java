package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.EstadoEnvio;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.event.ActionEvent;

public class RastreoEnvioController {

    @FXML private Circle c1, c2, c3;
    @FXML private Rectangle bar1, bar2;
    @FXML private javafx.scene.control.Label lblEstado, lblIdEnvio;

    private Envio envio;

    public void setEnvio(Envio envio) {
        this.envio = envio;

        lblIdEnvio.setText("ID Envío: " + envio.getIdEnvio());
        lblEstado.setText(envio.getEstadoEnvioTexto());

        actualizarProgreso();
    }

    private void actualizarProgreso() {
        // Reset
        c1.setFill(Color.GRAY); c2.setFill(Color.GRAY); c3.setFill(Color.GRAY);
        bar1.setFill(Color.LIGHTGRAY); bar2.setFill(Color.LIGHTGRAY);

        switch (envio.getEstado()) {
            case SOLICITADO:
                c1.setFill(Color.DODGERBLUE);
                break;

            case EN_RUTA:
                c1.setFill(Color.DODGERBLUE);
                bar1.setFill(Color.DODGERBLUE);
                c2.setFill(Color.DODGERBLUE);
                break;

            case ENTREGADO:
                c1.setFill(Color.DODGERBLUE);
                bar1.setFill(Color.DODGERBLUE);
                c2.setFill(Color.DODGERBLUE);
                bar2.setFill(Color.DODGERBLUE);
                c3.setFill(Color.DODGERBLUE);
                break;
        }
    }

    @FXML
    private void volver(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/ConsultarEnvios.fxml"
            ));

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
