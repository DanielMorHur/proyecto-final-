package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Usuario;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.proxy.ProxySistema;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.proxy.Sistema;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.factory.ModelFactory;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContrasena;
    @FXML private Label lblMensaje;

    private final ModelFactory modelFactory = ModelFactory.getInstance();

    @FXML
    public void handleLogin() {
        String nombreUsuario = txtUsuario.getText();
        String contrasena = txtContrasena.getText();

        Usuario usuarioEncontrado = modelFactory.buscarUsuario(nombreUsuario, contrasena);

        if (usuarioEncontrado != null) {
            Sistema proxy = new ProxySistema(usuarioEncontrado);
            Stage stage = (Stage) txtUsuario.getScene().getWindow();

            if (proxy.mostrarVista(stage)) {
                lblMensaje.setText("");
            } else {
                lblMensaje.setText("Error al cargar la vista.");
            }
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos.");
        }
    }
}
