package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.test;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.facade.LogisticsFacade;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Envio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Pago;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Tarifa;

import java.time.LocalDate;

public class TestFacade {

    public static void main(String[] args) {
        testFacade();
    }

    public static void testFacade() {
        System.out.println("=== PRUEBA DEL PATRÓN FACADE ===");

        Tarifa tarifa = new Tarifa(
                "T001",
                2000,
                10,
                5,
                1.2,
                LocalDate.now(),
                true
        );

        LogisticsFacade facade = new LogisticsFacade();

        Envio envio = facade.crearEnvio(12, 3, tarifa);

        System.out.println("Envío creado correctamente:");
        System.out.println("   ID: " + envio.getIdEnvio());
        System.out.println("   Peso: " + envio.getPeso() + " kg");
        System.out.println("   Volumen: " + envio.getVolumen() + " m³");
        System.out.println("   Costo total: $" + envio.getCosto());
        System.out.println("   Fecha de envío: " + envio.getFechaCreacion());
        System.out.println("   Fecha estimada de entrega: " + envio.getFechaEntrega());
        System.out.println();

        Pago pago = facade.procesarPago(envio);

        System.out.println("Pago procesado:");
        System.out.println("   ID Pago: " + pago.getIdPago());
        System.out.println("   Monto: $" + pago.getMonto());
        System.out.println("   Fecha de pago: " + pago.getFechaPago());
        System.out.println("   Estado: " + (pago.isAprovado() ? "Exitoso " : "Fallido "));
    }
}
