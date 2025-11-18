package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.facade.LogisticsFacade;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod.ServicioFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.*;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.ICalcularCostoStrategy;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EnvioController {

    @FXML private Label lblIdEnvio;
    @FXML private Label lblEstado;
    @FXML private TextField txtOrigen;
    @FXML private TextField txtDestino;
    @FXML private TextField txtPeso;
    @FXML private TextField txtVolumen;
    @FXML private CheckBox chkSeguro;
    @FXML private CheckBox chkFragil;
    @FXML private CheckBox chkFirma;
    @FXML private CheckBox chkPrioridad;
    @FXML private Label lblResultado;
    @FXML private Label lblCosto;

    private double costoActual = 0;
    private Envio envioActual;

    private final LogisticsFacade facade = new LogisticsFacade();
    private final ModelFactory modelFactory = ModelFactory.getInstance();

    public void setEnvioActual(Envio envio) {
        this.envioActual = envio;

        cargarDatosEnvio();
    }

    private void cargarDatosEnvio() {
        if (envioActual != null) {
            txtPeso.setText(String.valueOf(envioActual.getPeso()));
            txtVolumen.setText(String.valueOf(envioActual.getVolumen()));
            lblCosto.setText("$" + envioActual.getCosto());
        }
    }


    @FXML
    private void initialize() {
        lblEstado.setText("Pendiente");

    }

    @FXML
    private void calcularCosto() {
        try {
            double peso = Double.parseDouble(txtPeso.getText());
            double volumen = Double.parseDouble(txtVolumen.getText());

            Tarifa tarifa = modelFactory.getTarifaBase();

            ICalcularCostoStrategy estrategia = new CalculoRapido();
            if (peso < 5) estrategia = new CalculoEconomico();
            else if (txtDestino.getText().equalsIgnoreCase("internacional")) estrategia = new CalculoInternacional();

            CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);
            double costoBase = calculadora.calcular(peso, volumen, tarifa);

            List<IServicioAdicional> servicios = new ArrayList<>();
            if (chkSeguro.isSelected()) servicios.add(ServicioFactory.crearServicio(TipoServicio.SEGURO));
            if (chkFragil.isSelected()) servicios.add(ServicioFactory.crearServicio(TipoServicio.FRAGIL));
            if (chkFirma.isSelected()) servicios.add(ServicioFactory.crearServicio(TipoServicio.FIRMA_REQUERIDA));
            if (chkPrioridad.isSelected()) servicios.add(ServicioFactory.crearServicio(TipoServicio.PRIORIDAD));

            double costoServicios = servicios.stream()
                    .mapToDouble(IServicioAdicional::getCosto)
                    .sum();

            costoActual = costoBase + costoServicios;

            lblResultado.setText(String.format("💰 Costo total: $%.2f (base + servicios)", costoActual));

            envioActual = facade.crearEnvio(peso, volumen, tarifa);
            envioActual.setCosto(costoActual);
            modelFactory.getListaEnvios().add(envioActual);
            envioActual.setEstado(EstadoEnvio.SOLICITADO);
            lblEstado.setText(envioActual.getEstadoTexto());
            lblIdEnvio.setText(envioActual.getIdEnvio());
            lblEstado.setText("Cotizado");


        } catch (NumberFormatException e) {
            lblResultado.setText("⚠️ Ingrese valores válidos para peso y volumen.");
        }

    }

    @FXML
    private void pagarEnvio(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/pagos.fxml"
            ));

            Parent root = loader.load();

            PagosController controller = loader.getController();

            controller.setEnvioActual(this.envioActual);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Pasarela de Pago");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    private void consultarEnvios(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/consultarEnvios.fxml"
            ));

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Historial de Envíos");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void descargarReportes() {
        lblResultado.setText("📄 Reporte descargado correctamente.");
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
            stage.setTitle("Gestión del Cliente");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
