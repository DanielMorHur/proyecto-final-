package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.proxy;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller.ClienteController;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Usuario;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ProxySistema implements Sistema {

    private final Usuario usuario;
    private Sistema vistaReal;

    public ProxySistema(Usuario usuario) {
        this.usuario = usuario;
    }

    private boolean validar() {
        if (usuario == null) return false;

        if (usuario.getNombreUsuario().equalsIgnoreCase("Admin") &&
                usuario.getContrasena().equals("1234")) {
            vistaReal = new VistaAdmin();
            return true;
        } else {
            vistaReal = new VistaCliente();
            return true;
        }
    }

    @Override
    public boolean mostrarVista(Stage stage) {
        if (!validar()) {
            return false;
        }

        try {
            if (vistaReal instanceof VistaAdmin) {
                vistaReal.mostrarVista(stage);
                return true;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/cliente.fxml"
            ));
            Parent root = loader.load();

            ClienteController controller = loader.getController();
            controller.setUsuarioActual(usuario);

            stage.setScene(new Scene(root));
            stage.setTitle("Panel del Cliente - " + usuario.getNombreUsuario());
            stage.show();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
