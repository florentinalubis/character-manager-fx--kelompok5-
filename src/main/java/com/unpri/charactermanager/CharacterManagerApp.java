package com.unpri.charactermanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {


        URL view = getClass().getResource("/view/CharacterView.fxml");
        if (view == null) {
            throw new IllegalStateException(
                    "FXML resource not found: /view/CharacterView.fxml"
                );
        }

        URL view = getClass().getResource("/com/charactermanager/view/CharacterView.fxml");
        
        if (view == null) {
            throw new IllegalStateException(
                "FXML resource not found: /com/charactermanager/view/CharacterView.fxml"
            );
        }

        FXMLLoader loader = new FXMLLoader(view);
        Scene scene = new Scene(loader.load(), 1200, 750);

        stage.setTitle("Character Manager - Sprint #8");
        stage.setScene(scene);

        stage.setMinWidth(1000);
        stage.setMinHeight(650);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
