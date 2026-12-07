package Main;

import Utils.Navegacion;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    public static Stage stagePrincipal; 

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stagePrincipal = stage;
        stage.setResizable(false);
        Navegacion.cambiarEscena("/View/PantallaPrincipal.fxml", "Space Invaders");
    }
}