package com.ndagani;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Dashboard {

    public void show(Stage stage, String username, String role) {

        Label title = new Label("NDAGANI AGROVET");
        title.setFont(Font.font("Arial", 28));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");

        Label subtitle = new Label("Management System");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setTextFill(Color.WHITE);

        VBox header = new VBox(8, title, subtitle);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25));
        header.setStyle("-fx-background-color: #163B65;");

        Label welcome = new Label("Welcome, " + username);
        welcome.setFont(Font.font("Arial", 22));
        welcome.setStyle("-fx-font-weight: bold;");

        Label roleLabel = new Label("Your role: " + role);
        roleLabel.setFont(Font.font("Arial", 15));

        VBox content = new VBox(15, welcome, roleLabel);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(content);
        root.setStyle("-fx-background-color: #F4F7FB;");

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("Ndagani Agrovet - Dashboard");
        stage.setMinWidth(800);
        stage.setMinHeight(550);
        stage.setScene(scene);
        stage.show();
    }
}