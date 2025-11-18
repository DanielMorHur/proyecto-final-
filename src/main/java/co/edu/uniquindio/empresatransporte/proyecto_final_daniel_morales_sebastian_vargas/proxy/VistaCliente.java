package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.proxy;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class VistaCliente implements Sistema {

    @Override
    public boolean mostrarVista(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/co/edu/uniquindio/empresatransporte/proyecto_final_daniel_morales_sebastian_vargas/cliente.fxml"
            ));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle("Vista del Cliente");
            stage.show();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
