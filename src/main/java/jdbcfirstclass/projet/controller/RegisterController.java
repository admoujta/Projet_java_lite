package jdbcfirstclass.projet.controller;

import jdbcfirstclass.projet.model.utilisateur;
import jdbcfirstclass.projet.service.UtilisateurService;

import java.sql.SQLException;

public class RegisterController {

    private UtilisateurService service = new UtilisateurService();

    public void ajouter(utilisateur u) throws SQLException {

        service.ajouter(u);
    }
}