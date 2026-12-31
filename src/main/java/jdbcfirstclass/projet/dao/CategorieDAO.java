package jdbcfirstclass.projet.dao;

import jdbcfirstclass.projet.config.DatabaseConnection;
import jdbcfirstclass.projet.model.Categorie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDAO {

    // CREATE : Ajouter une categorie

    public void ajouter(Categorie c) throws SQLException {

        String sql = "INSERT INTO categories (nom) VALUES (?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNom());

            ps.executeUpdate();
        }
    }

    // READ : Afficher les categories

    public List<Categorie> afficher() throws SQLException {

        List<Categorie> categories = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Categorie c = new Categorie(
                        rs.getInt("id"),
                        rs.getString("nom")
                );

                categories.add(c);
            }
        }

        return categories;
    }

    // UPDATE : Modifier une categorie

    public void modifier(Categorie c) throws SQLException {

        String sql = "UPDATE categories SET nom = ? WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setInt(2, c.getId());

            ps.executeUpdate();
        }
    }

    // DELETE : Supprimer une categorie

    public void supprimer(int id) throws SQLException {

        String sql = "DELETE FROM categories WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}