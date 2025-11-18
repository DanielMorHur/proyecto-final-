package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.test;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.TipoServicio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class TestFactoryMethod {

    public static void main(String[] args) {
        testeoFactoryMethod();
    }

    public static void testeoFactoryMethod(){
        System.out.println("=== PRUEBA FACTORY METHOD ===");

        ModelFactory factory = ModelFactory.getInstance();

        for (IServicioAdicional servicioElejido : factory.getServicios()) {
            System.out.println(servicioElejido.getDescripcion() + " - Costo: $" + servicioElejido.getCosto());
        }

        System.out.println("Creando un nuevo servicio");
        IServicioAdicional nuevo = factory.crearServicio(TipoServicio.PRIORIDAD);
        System.out.println("Nuevo servicio: " + nuevo.getDescripcion() + " - Costo: $" + nuevo.getCosto());
    }
}
