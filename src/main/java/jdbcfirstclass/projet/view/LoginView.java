package jdbcfirstclass.projet.view;

import jdbcfirstclass.projet.controller.LoginController;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    private LoginController controller = new LoginController();

    public void afficher(Stage stage) {

        Label titre = new Label("Gestion de stock");

        Label labelEmail = new Label("Email");

        TextField email = new TextField();
        email.setMaxWidth(250);

        Label labelPassword = new Label("Mot de passe");

        PasswordField password = new PasswordField();
        password.setMaxWidth(250);

        Button connexion = new Button("Se connecter");

        Button register = new Button("Creer un compte");

        Label message = new Label();

        // Action du bouton connexion

        connexion.setOnAction(e -> {

            try {

                boolean resultat = controller.connecter(
                        email.getText(),
                        password.getText()
                );

                if (resultat) {

                    new StockView().afficher(stage);

                } else {

                    message.setText("Identifiants incorrects");
                    message.setStyle("-fx-text-fill: red;");
                }

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
                message.setStyle("-fx-text-fill: red;");
            }
        });

        // Action du bouton Register

        register.setOnAction(e -> {

            new registerview().afficher(stage);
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
                connexion,
                register,
                message
        );

        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("Connexion");
        stage.setScene(scene);
        stage.show();
    }
}