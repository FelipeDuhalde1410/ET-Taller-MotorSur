package motorsur;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent vista = FXMLLoader.load(getClass().getResource("/vista-principal.fxml"));
        Scene scena = new Scene(vista);
        primaryStage.setTitle("Motorsur");
        primaryStage.setScene(scena);
        primaryStage.show();

    }
}
