package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;

public interface ICalcularCostoStrategy {
    double calcularCosto(double peso, double volumen, Tarifa tarifa);
}
