package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.builder.UsuarioBuilder;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factoryMethod.ServicioFactory;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.*;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.services.IServicioAdicional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class ModelFactory {

    private static ModelFactory instance;

    private final ObservableList<Usuario> listaUsuarios = FXCollections.observableArrayList();
    private final List<IServicioAdicional> servicios = new ArrayList<>();
    private Tarifa tarifaBase;
    private final ObservableList<Envio> listaEnvios = FXCollections.observableArrayList();
    private final ObservableList<Repartidor> listaRepartidores = FXCollections.observableArrayList();

    private ModelFactory() {
        inicializarDatos();
    }

    public static ModelFactory getInstance() {
        if (instance == null) {
            instance = new ModelFactory();
        }
        return instance;
    }

    private void inicializarDatos() {
        listaRepartidores.addAll(
                new Repartidor("R001", 40, "6:00 am a 7:00 pm", true),
                new Repartidor("R002", 70, "7:00 pm a 3:00 am",false),
                new Repartidor("R003", 100, "3:00 am a 6:00 am", false)
        );


        listaUsuarios.addAll(
                new UsuarioBuilder()
                        .nombre("Admin General")
                        .correo("admin@empresa.com")
                        .contrasena("1234")
                        .identificacion("A001")
                        .telefono("3000000000")
                        .direccion(new Direccion("D1", 1, "Cra 10 #10-10", "Armenia", "4.534,-75.672"))
                        .nombreUsuario("Admin")
                        .build(),
                new UsuarioBuilder()
                        .nombre("Juan Pérez")
                        .correo("juan@correo.com")
                        .contrasena("abcd")
                        .identificacion("C001")
                        .telefono("3001112233")
                        .direccion(new Direccion("D2", 2, "Calle 20 #15-40", "Armenia", "4.533,-75.670"))
                        .nombreUsuario("Juanglop")
                        .build(),
                new UsuarioBuilder()
                        .nombre("Ana Gómez")
                        .correo("ana@correo.com")
                        .contrasena("xyz123")
                        .identificacion("C002")
                        .telefono("3015558899")
                        .direccion(new Direccion("D3", 3, "Av Bolívar #25-30", "Pereira", "4.813,-75.694"))
                        .nombreUsuario("ana007")
                        .build()
        );

        servicios.add(ServicioFactory.crearServicio(TipoServicio.SEGURO));
        servicios.add(ServicioFactory.crearServicio(TipoServicio.PRIORIDAD));
        servicios.add(ServicioFactory.crearServicio(TipoServicio.FIRMA_REQUERIDA));
        servicios.add(ServicioFactory.crearServicio(TipoServicio.FRAGIL));

        tarifaBase = new Tarifa(
                "T001",
                5000,
                1000,
                2000,
                1.0,
                LocalDate.now(),
                true
        );

        listaEnvios.add(new Envio(
                "E001", 10, 0.5, 45000, false,
                LocalDate.now(), LocalDate.now().plusDays(3)
        ));
        listaEnvios.get(0).setEstado(EstadoEnvio.EN_RUTA);

        listaEnvios.add(new Envio(
                "E002", 2, 0.2, 15000, true,
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(2)
        ));
        listaEnvios.get(1).setEstado(EstadoEnvio.ENTREGADO);

        listaEnvios.add(new Envio(
                "E003", 5.5, 0.3, 28000, false,
                LocalDate.of(2025, 1, 10), LocalDate.of(2025, 1, 15)
        ));
        listaEnvios.get(2).setEstado(EstadoEnvio.SOLICITADO);

        listaEnvios.add(new Envio(
                "E004", 12, 0.8, 52000, true,
                LocalDate.of(2025, 1, 20), LocalDate.of(2025, 1, 28)
        ));
        listaEnvios.get(3).setEstado(EstadoEnvio.EN_RUTA);

        listaEnvios.add(new Envio(
                "E005", 1.5, 0.1, 12000, true,
                LocalDate.of(2025, 2, 3), LocalDate.of(2025, 2, 7)
        ));
        listaEnvios.get(4).setEstado(EstadoEnvio.ENTREGADO);

        listaEnvios.add(new Envio(
                "E006", 8.2, 0.6, 41000, false,
                LocalDate.of(2025, 2, 15), LocalDate.of(2025, 2, 20)
        ));
        listaEnvios.get(5).setEstado(EstadoEnvio.INCIDENCIA);

        listaEnvios.add(new Envio(
                "E007", 20, 1.1, 95000, true,
                LocalDate.of(2025, 3, 2), LocalDate.of(2025, 3, 10)
        ));
        listaEnvios.get(6).setEstado(EstadoEnvio.EN_RUTA);

        listaEnvios.add(new Envio(
                "E008", 3.4, 0.2, 18000, true,
                LocalDate.of(2025, 3, 5), LocalDate.of(2025, 3, 7)
        ));
        listaEnvios.get(7).setEstado(EstadoEnvio.ENTREGADO);

        listaEnvios.add(new Envio(
                "E009", 7.0, 0.4, 33000, false,
                LocalDate.of(2025, 3, 12), LocalDate.of(2025, 3, 18)
        ));
        listaEnvios.get(8).setEstado(EstadoEnvio.SOLICITADO);

        listaEnvios.add(new Envio(
                "E010", 15, 0.9, 67000, true,
                LocalDate.of(2025, 4, 1), LocalDate.of(2025, 4, 6)
        ));
        listaEnvios.get(9).setEstado(EstadoEnvio.ENTREGADO);

        listaEnvios.add(new Envio(
                "E011", 4, 0.25, 21000, true,
                LocalDate.of(2025, 4, 12), LocalDate.of(2025, 4, 15)
        ));
        listaEnvios.get(10).setEstado(EstadoEnvio.EN_RUTA);

        listaEnvios.add(new Envio(
                "E012", 9.3, 0.7, 48000, false,
                LocalDate.of(2025, 4, 20), LocalDate.of(2025, 4, 27)
        ));
        listaEnvios.get(11).setEstado(EstadoEnvio.INCIDENCIA);
    }


    public ObservableList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public ObservableList<Repartidor> getListaRepartidores() {
        return listaRepartidores;
    }

    public ObservableList<Envio> getListaEnvios() {
        return listaEnvios;
    }

    public List<IServicioAdicional> getServicios() {
        return servicios;
    }

    public IServicioAdicional crearServicio(TipoServicio tipo) {
        IServicioAdicional nuevo = ServicioFactory.crearServicio(tipo);
        servicios.add(nuevo);
        return nuevo;
    }

    public Tarifa getTarifaBase() {
        return tarifaBase;
    }

    public Usuario buscarUsuario(String nombreUsuario, String contrasena) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getNombreUsuario().equals(nombreUsuario) && usuario.getContrasena().equals(contrasena)) {
                return usuario;
            }
        }
        return null;
    }
    public String generarIdEnvio() {
        int numero = listaEnvios.size() + 1;
        return "E" + String.format("%03d", numero);
    }
    public double tiempoPromedioEntrega() {
        if(listaEnvios.isEmpty()) return 0;
        double totalDias = 0;
        for (Envio e : listaEnvios) {
            totalDias += ChronoUnit.DAYS.between(e.getFechaCreacion(), e.getFechaEntrega());
        }
        return totalDias / listaEnvios.size();
    }

    public double ingresosPorPeriodo(LocalDate inicio, LocalDate fin) {
        return listaEnvios.stream()
                .filter(e -> !e.getFechaEntrega().isBefore(inicio) && !e.getFechaEntrega().isAfter(fin))
                .mapToDouble(Envio::getCosto)
                .sum();
    }

}
