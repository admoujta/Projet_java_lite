package jdbcfirstclass.projet.controller;

import jdbcfirstclass.projet.model.Produit;
import jdbcfirstclass.projet.service.ProduitService;

import java.sql.SQLException;
import java.util.List;

public class ProduitController {

    private ProduitService service = new ProduitService();

    // CREATE
    public void ajouter(Produit p) throws SQLException {

        service.ajouter(p);
    }

    // READ
    public List<Produit> afficher() throws SQLException {

        return service.afficher();
    }

    // UPDATE
    public void modifier(Produit p) throws SQLException {

        service.modifier(p);
    }

    // DELETE
    public void supprimer(int id) throws SQLException {

        service.supprimer(id);
    }
}