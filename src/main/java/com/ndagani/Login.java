
package com.ndagani;

import java.sql.SQLException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Login {

    public void show(Stage stage) {

        // Main heading
        Label title = new Label("NDAGANI AGROVET");
        title.setFont(Font.font("Arial", 28));
        title.setTextFill(Color.web("#163B65"));
        title.setStyle("-fx-font-weight: bold;");

        Label subtitle = new Label("Management System");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setTextFill(Color.web("#64748B"));

        // Username field
        Label usernameLabel = new Label("Username");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");
        usernameField.setPrefHeight(40);

        // Password field
        Label passwordLabel = new Label("Password");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefHeight(40);

        // Login button
        Button loginButton = new Button("LOGIN");
        loginButton.setPrefWidth(300);
        loginButton.setPrefHeight(45);

        loginButton.setStyle(
                "-fx-background-color: #163B65;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
        );

        // Login action
        loginButton.setOnAction(event -> {

            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                showMessage(
                        Alert.AlertType.WARNING,
                        "Missing Information",
                        "Please enter your username and password."
                );
                return;
            }

            try {

                String role = AuthService.authenticate(
                        username,
                        password
                );

                if (role != null) {

                    showMessage(
                            Alert.AlertType.INFORMATION,
                            "Login Successful",
                            "Welcome, " + username
                            + "\nYour role is: " + role
                    );

                } else {

                    showMessage(
                            Alert.AlertType.ERROR,
                            "Login Failed",
                            "Incorrect username or password."
                    );
                }

            } catch (SQLException e) {

                showMessage(
                        Alert.AlertType.ERROR,
                        "Database Error",
                        e.getMessage()
                );
            }
        });

        // Login form layout
        VBox layout = new VBox(12);

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setMaxWidth(420);

        layout.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;"
        );

        layout.getChildren().addAll(
                title,
                subtitle,
                new Label(" "),
                usernameLabel,
                usernameField,
                passwordLabel,
                passwordField,
                loginButton
        );

        // Main screen background
        VBox root = new VBox(layout);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.setStyle("-fx-background-color: #F4F7FB;");

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Ndagani Agrovet - Login");
        stage.setMinWidth(650);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    // Display messages
    private void showMessage(
            Alert.AlertType type,
            String title,
            String content) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);

        alert.showAndWait();
    }
}
