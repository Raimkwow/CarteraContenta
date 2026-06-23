package com.tfg.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/tfg/view/main-view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 1050, 720);
        scene.getStylesheets().add(App.class.getResource("/com/tfg/view/styles.css").toExternalForm());

        stage.setTitle("CarteraContenta");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(620);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
