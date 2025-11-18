package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.TipoServicio;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;

public class ServicioFactory {
    public static IServicioAdicional crearServicio(TipoServicio tipoServicio) {
        switch (tipoServicio) {
            case FRAGIL:
                return new ServicioFragil();
            case SEGURO:
                return new ServicioSeguro();
            case PRIORIDAD:
                return new ServicioPrioritario();
            case FIRMA_REQUERIDA:
                return new ServicioFirma();
            default:
                throw new IllegalArgumentException("Tipo de servicio no valido");
        }
    }
}
