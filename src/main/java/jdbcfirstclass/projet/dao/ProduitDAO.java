package jdbcfirstclass.projet.dao;

import jdbcfirstclass.projet.config.DatabaseConnection;
import jdbcfirstclass.projet.model.Produit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    // CREATE : Ajouter un produit

    public void ajouter(Produit p) throws SQLException {

        String sql = "INSERT INTO produits "
                + "(nom, prix, quantite, categorie_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrix());
            ps.setInt(3, p.getQuantite());
            ps.setInt(4, p.getCategorieId());

            ps.executeUpdate();
        }
    }

    // READ : Afficher les produits

    public List<Produit> afficher() throws SQLException {

        List<Produit> liste = new ArrayList<>();

        String sql = "SELECT p.*, c.nom AS categorie_nom "
                + "FROM produits p "
                + "JOIN categories c ON p.categorie_id = c.id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Produit p = new Produit(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("prix"),
                        rs.getInt("quantite"),
                        rs.getInt("categorie_id")
                );

                p.setCategorieNom(
                        rs.getString("categorie_nom")
                );

                liste.add(p);
            }
        }

        return liste;
    }
    // UPDATE : Modifier un produit

    public void modifier(Produit p) throws SQLException {

        String sql = "UPDATE produits SET "
                + "nom = ?, prix = ?, quantite = ?, "
                + "categorie_id = ? WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrix());
            ps.setInt(3, p.getQuantite());
            ps.setInt(4, p.getCategorieId());
            ps.setInt(5, p.getId());

            ps.executeUpdate();
        }
    }

    // DELETE : Supprimer un produit

    public void supprimer(int id) throws SQLException {

        String sql = "DELETE FROM produits WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}