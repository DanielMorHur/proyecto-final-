package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class ServicioSeguro implements IServicioAdicional {
    @Override
    public String getDescripcion() {
        return "Servicio de seguro para envio";
    }
    @Override
    public double getCosto() {
        return 50000;
    }
}
