package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.utilisateurDAO;
import jdbcfirstclass.projet.model.utilisateur;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class UtilisateurService {

    private utilisateurDAO dao = new utilisateurDAO();

    // Register : Ajouter un utilisateur

    public void ajouter(utilisateur u) throws SQLException {

        verifier(u);

        try {

            dao.ajouter(u);

        } catch (SQLIntegrityConstraintViolationException e) {

            if (e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Cette adresse email existe deja !");
            }

            throw e;
        }
    }

    // Login : Connecter un utilisateur

    public boolean connecter(String email, String password)
            throws SQLException {

        verifier_email(email);

        if (password == null || password.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Mot de passe obligatoire");
        }

        String motDePasse = dao.chercherMotDePasse(email.trim());

        if (motDePasse != null && motDePasse.equals(password)) {
            return true;
        }

        return false;
    }

    // Verification des regles metier

    private void verifier(utilisateur u) {

        verifier_email(u.getEmail());

        if (u.getMotDePasse() == null ||
                u.getMotDePasse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Mot de passe obligatoire");
        }

        u.setEmail(u.getEmail().trim());
    }

    // Verification de l'adresse Gmail

    private void verifier_email(String email) {

        if (email == null || email.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Email obligatoire");
        }

        if (!email.trim().matches("[a-zA-Z0-9.]+@gmail\\.com")) {

            throw new IllegalArgumentException(
                    "Adresse Gmail invalide");
        }
    }
}