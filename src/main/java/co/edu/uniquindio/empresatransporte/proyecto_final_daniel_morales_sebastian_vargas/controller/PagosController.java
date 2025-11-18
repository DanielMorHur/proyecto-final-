package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class PagosController {

    @FXML private RadioButton rbTarjeta;
    @FXML private RadioButton rbContraEntrega;
    @FXML private TextField txtNumeroTarjeta;
    @FXML private TextField txtCVC;
    @FXML private TextField txtExpiracion;
    @FXML private Label lblResultado;

    private Envio envioActual;

    public void setEnvioActual(Envio envio) {
        this.envioActual = envio;
    }

    @FXML
    private void initialize() {
        ToggleGroup tg = new ToggleGroup();
        rbTarjeta.setToggleGroup(tg);
        rbContraEntrega.setToggleGroup(tg);

        mostrarCamposTarjeta(false);
    }

    @FXML
    private void seleccionarMetodoPago() {
        boolean tarjeta = rbTarjeta.isSelected();
        mostrarCamposTarjeta(tarjeta);
    }

    private void mostrarCamposTarjeta(boolean mostrar) {
        txtNumeroTarjeta.setDisable(!mostrar);
        txtCVC.setDisable(!mostrar);
        txtExpiracion.setDisable(!mostrar);
    }

    @FXML
    private void confirmarPago(ActionEvent event) {

        if (envioActual == null) {
            lblResultado.setText("⚠️ No se ha recibido información del envío. Regrese atrás y calcule el costo.");
            return;
        }

        if (rbTarjeta.isSelected()) {
            // ----- PAGO CON TARJETA SIMULADO -----
            if (txtNumeroTarjeta.getText().isEmpty() ||
                    txtCVC.getText().isEmpty() ||
                    txtExpiracion.getText().isEmpty()) {

                lblResultado.setText("⚠️ Complete los datos de la tarjeta.");
                return;
            }

            // Sin validación real, solo simulación:
            envioActual.setPagado(true);
            lblResultado.setText("✅ Pago exitoso con tarjeta.");
        }
        else if (rbContraEntrega.isSelected()) {

            // ----- PAGO CONTRA ENTREGA -----
            envioActual.setPagado(false); // sigue pendiente de pago
            lblResultado.setText("📦 El pago se realizará contra entrega.");
        }
        else {
            lblResultado.setText("⚠️ Seleccione un método de pago.");
        }
    }

    @FXML
    private void volver(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/envio.fxml"
            ));

            Parent root = loader.load();

            // Recuperamos el controlador de EnvioController
            EnvioController controller = loader.getController();

            // Enviamos de nuevo el envioActual
            controller.setEnvioActual(envioActual);

            // Mostrar la vista
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Solicitud de envío");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
