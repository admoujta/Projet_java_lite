package jdbcfirstclass.projet.config;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection con = DatabaseConnection.getConnection()) {

            System.out.println("Connexion réussie !");

        } catch (SQLException e) {

            System.out.println("Erreur de connexion !");
            System.out.println(e.getMessage());
        }
    }
}