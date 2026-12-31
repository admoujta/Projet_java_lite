package jdbcfirstclass.projet.service;

import jdbcfirstclass.projet.dao.ProduitDAO;
import jdbcfirstclass.projet.model.Produit;

import java.sql.SQLException;
import java.util.List;

public class ProduitService {

    private ProduitDAO dao = new ProduitDAO();

    // Ajouter un produit

    public void ajouter(Produit p) throws SQLException {

        verifier(p);

        dao.ajouter(p);
    }

    // Afficher les produits

    public List<Produit> afficher() throws SQLException {

        return dao.afficher();
    }

    // Modifier un produit

    public void modifier(Produit p) throws SQLException {

        verifier(p);

        dao.modifier(p);
    }

    // Supprimer un produit

    public void supprimer(int id) throws SQLException {

        dao.supprimer(id);
    }

    // Verification des regles metier

    private void verifier(Produit p) {

        if (p.getNom() == null || p.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }

        if (p.getPrix() <= 0) {
            throw new IllegalArgumentException("Prix invalide");
        }

        if (p.getQuantite() < 0) {
            throw new IllegalArgumentException("Quantite invalide");
        }

        if (p.getCategorieId() <= 0) {
            throw new IllegalArgumentException("Categorie invalide");
        }
    }
}