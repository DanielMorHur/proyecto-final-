package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.ICalcularCostoStrategy;

public class CalculoEconomico implements ICalcularCostoStrategy {
    @Override
    public double calcularCosto(double peso, double volumen, Tarifa tarifa) {
        return tarifa.getTarifaBase() + (peso * 5) + (volumen * 2);
    }
}
