package org.example.prog2_uebung10_eileenvirginia;

import javafx.application.Application; import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

import static javafx.application.Application.launch;

public class CurrencyApplication extends Application{
    @Override
    public void start(Stage stage)throws IOException {
    // hier: TODO: die Bühne aufsetzen und Ihre UI-Elemente zeigen!
        FXMLLoader fxmlLoader = new FXMLLoader(
                CurrencyApplication.class.getResource("currency-view.fxml")
        );
        Stage stage1 = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        stage1.setTitle("Währungsrechner");
        stage1.setScene(scene);
        stage1.show();
    }
    public static void main(String[] args) {
       launch(args);
    }
}
