package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.CategorieDAO;
import jdbcfirstclass.projet.model.Categorie;

import java.sql.SQLException;
import java.util.List;

public class CategorieService {

    private CategorieDAO dao = new CategorieDAO();

    // Ajouter une categorie

    public void ajouter(Categorie c) throws SQLException {

        verifier(c);

        dao.ajouter(c);
    }

    // Afficher les categories

    public List<Categorie> afficher() throws SQLException {

        return dao.afficher();
    }

    // Modifier une categorie

    public void modifier(Categorie c) throws SQLException {

        verifier(c);

        dao.modifier(c);
    }

    // Supprimer une categorie

    public void supprimer(int id) throws SQLException {

        dao.supprimer(id);
    }

    // Verification des regles metier

    private void verifier(Categorie c) {

        if (c.getNom() == null || c.getNom().trim().isEmpty()) {

            throw new IllegalArgumentException("Nom obligatoire");
        }
    }
}