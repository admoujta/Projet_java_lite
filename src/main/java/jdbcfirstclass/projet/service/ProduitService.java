package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.ProduitDAO;
import jdbcfirstclass.projet.model.Produit;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class ProduitService {

    private ProduitDAO dao = new ProduitDAO();

    // CREATE : Ajouter un produit

    public void ajouter(Produit p) throws SQLException {

        verifier(p);

        try {
            dao.ajouter(p);

        } catch (SQLIntegrityConstraintViolationException e) {

            if (e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Ce produit existe deja dans cette categorie !");
            }

            throw e;
        }
    }

    // READ : Afficher les produits

    public List<Produit> afficher() throws SQLException {

        return dao.afficher();
    }

    // UPDATE : Modifier un produit

    public void modifier(Produit p) throws SQLException {

        verifier(p);

        try {
            dao.modifier(p);

        } catch (SQLIntegrityConstraintViolationException e) {

            if (e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Ce produit existe deja dans cette categorie !");
            }

            throw e;
        }
    }

    // DELETE : Supprimer un produit

    public void supprimer(int id) throws SQLException {

        dao.supprimer(id);
    }

    // Verification des regles metier

    private void verifier(Produit p) {

        if (p.getNom() == null ||
                p.getNom().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nom obligatoire");
        }

        if (!Double.isFinite(p.getPrix()) || p.getPrix() <= 0) {

            throw new IllegalArgumentException(
                    "Prix invalide");
        }

        if (p.getQuantite() < 0) {

            throw new IllegalArgumentException(
                    "Quantite invalide");
        }

        if (p.getCategorieId() <= 0) {

            throw new IllegalArgumentException(
                    "Categorie obligatoire");
        }

        p.setNom(p.getNom().trim());
    }
}