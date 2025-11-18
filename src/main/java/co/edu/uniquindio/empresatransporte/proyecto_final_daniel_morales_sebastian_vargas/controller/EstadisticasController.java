package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.EstadoEnvio;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.scene.Parent;

import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class EstadisticasController {

    @FXML private BarChart<String, Number> barrasIngresos;
    @FXML private PieChart pieServicios;

    @FXML
    public void initialize() {
        cargarIngresoMensual();
        cargarDistribucionEnvios();
    }

    private void cargarIngresoMensual() {

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Ingresos por mes");

        Map<Integer, Double> ingresosPorMes =
                ModelFactory.getInstance().getListaEnvios()
                        .stream()
                        .collect(Collectors.groupingBy(
                                e -> e.getFechaEntrega().getMonthValue(),
                                Collectors.summingDouble(Envio::getCosto)
                        ));

        ingresosPorMes.forEach((mes, ingresos) -> {
            String nombreMes = java.time.Month.of(mes)
                    .getDisplayName(TextStyle.SHORT, new Locale("es", "ES"));

            serie.getData().add(new XYChart.Data<>(nombreMes, ingresos));
        });

        barrasIngresos.getData().clear();
        barrasIngresos.getData().add(serie);
    }

    private void cargarDistribucionEnvios() {

        Map<EstadoEnvio, Long> conteo =
                ModelFactory.getInstance().getListaEnvios()
                        .stream()
                        .collect(Collectors.groupingBy(Envio::getEstado, Collectors.counting()));

        pieServicios.getData().clear();

        conteo.forEach((estado, cantidad) -> {

            String nombreEstado = switch (estado) {
                case SOLICITADO -> "Solicitado";
                case EN_RUTA -> "En Ruta";
                case ENTREGADO -> "Entregado";
                case INCIDENCIA -> "Con Incidencia";
                default -> estado.toString();
            };

            pieServicios.getData().add(new PieChart.Data(nombreEstado, cantidad));
        });
    }


    @FXML
    private void volver(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/adminMenu.fxml"
            ));
            Parent root = loader.load();
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Panel de Administración");
            stage.show();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
