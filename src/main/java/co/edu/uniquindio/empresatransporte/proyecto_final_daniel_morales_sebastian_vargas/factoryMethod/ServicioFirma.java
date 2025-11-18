package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class ServicioFirma implements IServicioAdicional {
    @Override
    public String getDescripcion() {
        return "Servicio de envio para Firma requerida";
    }
    @Override
    public double getCosto() {
        return 30000;
    }
}
