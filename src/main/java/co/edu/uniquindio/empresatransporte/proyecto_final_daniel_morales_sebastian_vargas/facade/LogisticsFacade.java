package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.facade;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.*;

import java.time.LocalDate;

public class LogisticsFacade {

    public Envio crearEnvio(double peso, double volumen, Tarifa tarifa) {

        String id = ModelFactory.getInstance().generarIdEnvio();

        double costo = calcularCostoEnvio(peso, volumen, tarifa);

        return new Envio(id, peso, volumen, costo, false,
                LocalDate.now(), LocalDate.now().plusDays(3));
    }


    public double calcularCostoEnvio(double peso, double volumen, Tarifa tarifa) {
        return tarifa.getTarifaBase()
                + peso * tarifa.getCostoKilometro()
                + volumen * tarifa.getCostoMetroCubico();
    }

    public Pago procesarPago(Envio envio) {
        System.out.println("Procesando pago del envío: " + envio.getIdEnvio());
        return new Pago("P001", envio.getCosto(), LocalDate.now(), true);
    }
}