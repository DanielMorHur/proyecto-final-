package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.test;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.strategy.*;


import java.time.LocalDate;

public class TestStrategy {
    public static void main(String[] args) {
        testeoStrategy();
    }
    public static void testeoStrategy(){
        System.out.println("=== PRUEBA DEL PATRÓN STRATEGY ===\n");

        Tarifa tarifa = new Tarifa("T001", 15000, 10, 5, 1.2, LocalDate.now(), true);

        CalculadoraEnvio calculadora = new CalculadoraEnvio(new CalculoEconomico());

        double peso = 10;
        double volumen = 4;

        double costoEconomico = calculadora.calcular(peso, volumen, tarifa);
        System.out.println("Costo con estrategia ECONÓMICA: $" + costoEconomico);

        calculadora.setEstrategia(new CalculoRapido());
        double costoRapido = calculadora.calcular(peso, volumen, tarifa);
        System.out.println("Costo con estrategia RÁPIDA: $" + costoRapido);

        calculadora.setEstrategia(new CalculoInternacional());
        double costoInternacional = calculadora.calcular(peso, volumen, tarifa);
        System.out.println("Costo con estrategia INTERNACIONAL: $" + costoInternacional);
    }
}
