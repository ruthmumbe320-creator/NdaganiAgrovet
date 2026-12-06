
package com.ndagani.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;

public class MainController {

    @FXML
    private MenuItem posMenu;

    @FXML
    private MenuItem stockMenu;

    @FXML
    private MenuItem syncMenu;

    @FXML
    private MenuItem backOfficeMenu;

    @FXML
    private MenuItem logoutMenu;

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label roleLabel;

    public void setUser(String username, String role) {

        welcomeLabel.setText("Welcome, " + username);
        roleLabel.setText("Your role: " + role);

        posMenu.setDisable(false);

        stockMenu.setDisable(
                role.equalsIgnoreCase("CASHIER")
        );

        syncMenu.setDisable(
                role.equalsIgnoreCase("CASHIER")
        );

        backOfficeMenu.setDisable(
                !role.equalsIgnoreCase("ADMIN")
        );
    }
}
