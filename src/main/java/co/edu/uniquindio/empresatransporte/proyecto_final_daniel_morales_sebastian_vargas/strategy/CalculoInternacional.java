package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.ICalcularCostoStrategy;

public class CalculoInternacional implements ICalcularCostoStrategy {
    @Override
    public double calcularCosto(double peso, double volumen, Tarifa tarifa) {
        double costoBase = tarifa.getTarifaBase() + (peso * 20) + (volumen * 15);
        return costoBase * 1.25;
    }
}
