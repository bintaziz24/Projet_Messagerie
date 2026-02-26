package sn.projet_messagerie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.application.Platform;

import java.io.*;
import java.net.Socket;

public class LoginController {

    @FXML
    private Button btn_seconnecter;

    @FXML
    private Hyperlink hyperlink_Inscription;

    @FXML
    private PasswordField password;

    @FXML
    private TextField username;

    // Adresse du serveur et port
    private final String SERVER_IP = "localhost";
    private final int SERVER_PORT = 1234;

    @FXML
    void SeConnecter(ActionEvent event) {

        try {
            Socket socket = new Socket("localhost", 1234);

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String message = "LOGIN " + username.getText()
                    + " " + password.getText();

            out.println(message);

            String response = in.readLine();

            if ("SUCCESS".equals(response)) {
                System.out.println("Connexion réussie !");
            } else {
                System.out.println("Erreur login !");
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void lien_vers_inscription(ActionEvent event) {
        // Ici tu peux charger register.fxml
        showAlert("Info", "Redirection vers la page d'inscription !");
    }

    // Méthode utilitaire pour afficher une alerte
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}