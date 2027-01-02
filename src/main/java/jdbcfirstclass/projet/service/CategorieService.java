package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.CategorieDAO;
import jdbcfirstclass.projet.model.Categorie;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class CategorieService {

    private CategorieDAO dao = new CategorieDAO();

    // Ajouter une categorie
    public void ajouter(Categorie c) throws SQLException {

        verifier(c);

        try {
            dao.ajouter(c);
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Cette categorie existe deja !");
            }
            throw e;
        }
    }

    // Afficher les categories
    public List<Categorie> afficher() throws SQLException {
        return dao.afficher();
    }

    // Modifier une categorie
    public void modifier(Categorie c) throws SQLException {

        verifier(c);

        try {
            dao.modifier(c);
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Cette categorie existe deja !");
            }
            throw e;
        }
    }

    // Supprimer une categorie
    public void supprimer(int id) throws SQLException {
        dao.supprimer(id);
    }

    // Verification
    private void verifier(Categorie c) {

        if (c.getNom() == null ||
                c.getNom().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nom obligatoire");
        }

        c.setNom(c.getNom().trim());
    }
}