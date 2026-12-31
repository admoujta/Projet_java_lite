package jdbcfirstclass.projet.dao;

import jdbcfirstclass.projet.config.DatabaseConnection;
import jdbcfirstclass.projet.model.utilisateur;

import java.sql.*;

public class utilisateurDAO {

    // CREATE : Ajouter un utilisateur

    public void ajouter(utilisateur u) throws SQLException {

        String sql = "INSERT INTO utilisateur "
                + "(email, mdp) "
                + "VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getEmail());
            ps.setString(2, u.getMotDePasse());

            ps.executeUpdate();
        }
    }

    // READ : Chercher le mot de passe

    public String chercherMotDePasse(String email)
            throws SQLException {

        String sql = "SELECT mdp FROM utilisateur WHERE email = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return rs.getString("mdp");
                }

                return null;
            }
        }
    }
}