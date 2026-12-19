package cl.duoc.tecnofix;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/tecnofix/view/main-view.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 1000, 620);
        scene.getStylesheets().add(getClass().getResource("/cl/duoc/tecnofix/css/styles.css").toExternalForm());
        stage.setTitle("TecnoFix - Gestión de Servicio Técnico");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}