package jdbcfirstclass.projet.controller;

import jdbcfirstclass.projet.service.UtilisateurService;
import java.sql.SQLException;

public class LoginController {

    private UtilisateurService service = new UtilisateurService();

    public boolean connecter(String email, String password)
            throws SQLException {

        return service.connecter(email, password);
    }
}