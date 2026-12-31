package jdbcfirstclass.projet.view;

import jdbcfirstclass.projet.controller.RegisterController;
import jdbcfirstclass.projet.model.utilisateur;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class registerview {

    private RegisterController controller = new RegisterController();

    public void afficher(Stage stage) {

        Label titre = new Label("Inscription");

        Label labelEmail = new Label("Email");

        TextField email = new TextField();
        email.setMaxWidth(250);

        Label labelPassword = new Label("Mot de passe");

        PasswordField password = new PasswordField();
        password.setMaxWidth(250);

        Button inscrire = new Button("S'inscrire");

        Button retour = new Button("Retour a la connexion");

        Label message = new Label();

        // Action du bouton inscription

        inscrire.setOnAction(e -> {

            try {

                utilisateur u = new utilisateur(
                        0,
                        email.getText(),
                        password.getText()
                );

                controller.ajouter(u);

                message.setText("Compte cree avec succes");
                message.setStyle("-fx-text-fill: green;");

                email.clear();
                password.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
                message.setStyle("-fx-text-fill: red;");
            }
        });

        // Retour vers LoginView

        retour.setOnAction(e -> {

            new LoginView().afficher(stage);
        });

        // Organisation de l'interface

        VBox root = new VBox(10);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                titre,
                labelEmail,
                email,
                labelPassword,
                password,
                inscrire,
                message,
                retour
        );

        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("Inscription");
        stage.setScene(scene);
        stage.show();
    }
}