package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.builder.UsuarioBuilder;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.dto.UsuarioDTO;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.mapper.UsuarioMapper;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Direccion;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ClienteController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCalle;
    @FXML private TextField txtCiudad;

    private Usuario usuarioActual;

    @FXML
    public void initialize() {
    }

    @FXML
    private void cerrarSesion(javafx.event.ActionEvent event) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/login.fxml"
            ));
            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root));
            stage.setTitle("Inicio de Sesión");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarDatos() {
        if (usuarioActual == null) {
            System.err.println("No se puede cargar datos: usuarioActual es null");
            return;
        }

        UsuarioDTO dto = UsuarioMapper.toDTO(usuarioActual);
        if (dto == null) {
            System.err.println("Usuario es null, revisar mapeo");
            return;
        }

        txtNombre.setText(dto.getNombre());
        txtCorreo.setText(dto.getCorreo());
        txtTelefono.setText(dto.getTelefono());
        txtCalle.setText(dto.getCalle());
        txtCiudad.setText(dto.getCiudad());
    }


    @FXML
    private void guardarCambios() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre(txtNombre.getText());
        dto.setCorreo(txtCorreo.getText());
        dto.setTelefono(txtTelefono.getText());
        dto.setCalle(txtCalle.getText());
        dto.setCiudad(txtCiudad.getText());

        usuarioActual = UsuarioMapper.toEntity(dto);
        mostrarAlerta("Perfil actualizado con éxito");
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario != null) {
            cargarDatos();
        } else {
            System.err.println("Usuario actual es null en Cliente");
        }
    }


    @FXML
    private void abrirVistaCotizar(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/cotizar.fxml"
            ));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cotización de Envío");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}







