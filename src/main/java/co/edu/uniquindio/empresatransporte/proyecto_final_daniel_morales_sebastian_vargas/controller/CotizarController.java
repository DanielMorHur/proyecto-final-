package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Usuario;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.scene.Parent;

public class CotizarController {

    @FXML private TextField txtOrigen;
    @FXML private TextField txtDestino;
    @FXML private TextField txtPeso;
    @FXML private TextField txtVolumen;
    @FXML private ComboBox<String> cbPrioridad;
    @FXML private Label lblResultado;
    private Usuario usuarioActual  ;

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }


    @FXML
    public void initialize() {
        // inicializar valores de la combo si no vienen desde FXML
        if (cbPrioridad.getItems().isEmpty()) {
            cbPrioridad.getItems().addAll("Normal", "Alta", "Urgente", "Internacional");
        }
    }

    @FXML
    private void calcularTarifa() {
        try {
            double peso = Double.parseDouble(txtPeso.getText());
            double volumen = Double.parseDouble(txtVolumen.getText());
            String prioridad = cbPrioridad.getValue();

            if (prioridad == null) {
                lblResultado.setText("⚠️ Seleccione una prioridad.");
                return;
            }

            Tarifa tarifa = new Tarifa(
                    "T1",
                    10000,
                    500,
                    200,
                    1.0,
                    java.time.LocalDate.now(),
                    true
            );

            CalculadoraEnvio calculadora;
            switch (prioridad) {
                case "Alta":
                    calculadora = new CalculadoraEnvio(new CalculoRapido());
                    break;
                case "Urgente":
                    calculadora = new CalculadoraEnvio(new CalculoRapido());
                    break;
                case "Internacional":
                    calculadora = new CalculadoraEnvio(new CalculoInternacional());
                    break;
                default:
                    calculadora = new CalculadoraEnvio(new CalculoEconomico());
                    break;
            }

            double costo = calculadora.calcular(peso, volumen, tarifa);
            lblResultado.setText("💰 Costo estimado del envío: $" + String.format("%.2f", costo));

        } catch (NumberFormatException e) {
            lblResultado.setText("⚠️ Ingrese valores numéricos válidos en peso y volumen.");
        } catch (Exception e) {
            lblResultado.setText("⚠️ Error al calcular la tarifa.");
            e.printStackTrace();
        }
    }

    @FXML
    private void volverAlMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/login.fxml"
            ));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Inicio de Sesión");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirVistaEnvio(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/envio.fxml"
            ));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestión de Envíos");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
