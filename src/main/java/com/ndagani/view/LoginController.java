
package com.ndagani.view;

import com.ndagani.AuthService;
import java.io.IOException;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Label messageLabel;

    private int failedAttempts = 0;

    @FXML
    private void handleLogin() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter your username and password.");
            return;
        }

        try {
            String role = AuthService.authenticate(username, password);

            if (role != null) {

                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Login successful!");

                openMainWindow(username, role);

            } else {

                failedAttempts++;

                if (failedAttempts >= 3) {
                    lockLoginButton();
                } else {
                    messageLabel.setText(
                            "Incorrect username or password. Attempts remaining: "
                            + (3 - failedAttempts)
                    );
                }
            }

        } catch (Exception e) {
            messageLabel.setText("Login error: " + e.getMessage());
        }
    }

    private void lockLoginButton() {

        loginButton.setDisable(true);

        messageLabel.setText(
                "Too many failed attempts. Try again in 30 seconds."
        );

        PauseTransition pause = new PauseTransition(
                Duration.seconds(30)
        );

        pause.setOnFinished(event -> {
            failedAttempts = 0;
            loginButton.setDisable(false);
            messageLabel.setText("You can try logging in again.");
        });

        pause.play();
    }

    private void openMainWindow(String username, String role)
            throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/main.fxml")
        );

        Parent root = loader.load();

        MainController controller = loader.getController();
        controller.setUser(username, role);

        Stage stage = (Stage) loginButton.getScene().getWindow();

        stage.setTitle("Ndagani Agrovet - Management System");
        stage.setScene(new Scene(root, 1100, 700));
        stage.centerOnScreen();
    }
}
