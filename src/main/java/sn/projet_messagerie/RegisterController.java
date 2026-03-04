package sn.projet_messagerie;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.awt.event.ActionEvent;

public class RegisterController {
    @FXML
    private PasswordField id_confirme;

    @FXML
    private TextField id_email;

    @FXML
    private Button id_inscrire;

    @FXML
    private Hyperlink id_lien_connexion;

    @FXML
    private PasswordField id_mot_de_passe;

    @FXML
    private TextField id_nom;

    @FXML
    void lien_vers_connexion(ActionEvent event) {

    }

}
