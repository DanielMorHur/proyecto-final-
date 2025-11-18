package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.ICalcularCostoStrategy;

public class CalculadoraEnvio {
    private ICalcularCostoStrategy estrategia;

    public CalculadoraEnvio(ICalcularCostoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(ICalcularCostoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double peso, double volumen, Tarifa tarifa) {
        return estrategia.calcularCosto(peso, volumen, tarifa);
    }
}
