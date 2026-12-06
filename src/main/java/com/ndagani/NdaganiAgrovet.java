package com.ndagani;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NdaganiAgrovet extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // Load the login screen from the FXML file
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/login.fxml")
        );

        Parent root = loader.load();

        // Configure the application window
        stage.setTitle("Ndagani Agrovet - Login");
        stage.setScene(new Scene(root, 900, 600));
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}