module co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas to javafx.fxml;
    opens co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model to javafx.base;
    exports co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas;
    exports co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller;
    opens co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.controller to javafx.fxml;
}