package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class ServicioFragil implements IServicioAdicional {
    public String getDescripcion() {
        return "Servicio de envio Fragil";
    }
    public double getCosto() {
        return 25000;
    }
}
