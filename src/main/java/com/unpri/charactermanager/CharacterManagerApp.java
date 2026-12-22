
package com.unpri.charactermanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Mengambil file tampilan FXML
        URL view = getClass().getResource(
                "/com/charactermanager/view/CharacterView.fxml"
        );

        // Memastikan file FXML ditemukan
        if (view == null) {
            throw new IllegalStateException(
                    "FXML resource not found: "
                    + "/com/charactermanager/view/CharacterView.fxml"
            );
        }

        // Memuat tampilan aplikasi
        FXMLLoader loader = new FXMLLoader(view);
        Scene scene = new Scene(loader.load(), 1200, 750);

        // Mengatur jendela aplikasi Sprint #8
        stage.setTitle("Character Manager - Sprint #8");
        stage.setScene(scene);

        // Mengatur ukuran minimum jendela
        stage.setMinWidth(1000);
        stage.setMinHeight(650);

        // Menampilkan aplikasi
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
