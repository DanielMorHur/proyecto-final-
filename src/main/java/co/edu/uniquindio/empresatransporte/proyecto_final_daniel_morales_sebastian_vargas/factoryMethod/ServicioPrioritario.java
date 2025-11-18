package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class ServicioPrioritario implements IServicioAdicional {
    @Override
    public String getDescripcion() {
        return "servicio de envio prioritario";
    }
    @Override
    public double getCosto() {
        return 80000;
    }
}
