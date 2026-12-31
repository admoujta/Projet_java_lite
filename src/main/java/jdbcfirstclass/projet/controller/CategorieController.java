package jdbcfirstclass.projet.controller;

import jdbcfirstclass.projet.model.Categorie;
import jdbcfirstclass.projet.service.CategorieService;

import java.sql.SQLException;
import java.util.List;

public class CategorieController {

    private CategorieService service = new CategorieService();

    // CREATE
    public void ajouter(Categorie c) throws SQLException {

        service.ajouter(c);
    }

    // READ
    public List<Categorie> afficher() throws SQLException {

        return service.afficher();
    }

    // UPDATE
    public void modifier(Categorie c) throws SQLException {

        service.modifier(c);
    }

    // DELETE
    public void supprimer(int id) throws SQLException {

        service.supprimer(id);
    }
}