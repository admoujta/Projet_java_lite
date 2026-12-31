package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.utilisateurDAO;
import jdbcfirstclass.projet.model.utilisateur;

import java.sql.SQLException;

public class UtilisateurService {

    private utilisateurDAO dao = new utilisateurDAO();

    // Register : Ajouter un utilisateur

    public void ajouter(utilisateur u) throws SQLException {

        verifier(u);

        dao.ajouter(u);
    }

    // Login : Connecter un utilisateur

    public boolean connecter(String email, String password)
            throws SQLException {

        String motDePasse = dao.chercherMotDePasse(email);

        if (motDePasse != null && motDePasse.equals(password)) {
            return true;
        }

        return false;
    }

    // Verification des regles metier

    private void verifier(utilisateur u) {

        if (u.getEmail() == null || u.getEmail().trim().isEmpty()) {

            throw new IllegalArgumentException("Email obligatoire");
        }

        if (u.getMotDePasse() == null ||
                u.getMotDePasse().trim().isEmpty()) {

            throw new IllegalArgumentException("Mot de passe obligatoire");
        }
    }
    private void verifier_email(String email){
        if(email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email obligatoire");
        }
        if(!(email.matches("[a-zA-Z0-9.]+@gmail\\\\.com")))
        {
            throw new IllegalArgumentException("Adresse invalide");
        }
    }
}