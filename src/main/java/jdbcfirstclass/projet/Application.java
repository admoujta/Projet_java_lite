package jdbcfirstclass.projet;

import javafx.stage.Stage;
import jdbcfirstclass.projet.view.LoginView;

public class Application extends javafx.application.Application {

    @Override
    public void start(Stage stage) {

        LoginView login = new LoginView();

        login.afficher(stage);
    }
}