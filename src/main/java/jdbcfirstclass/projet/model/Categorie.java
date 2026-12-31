package jdbcfirstclass.projet.model;

public class Categorie {

    // Attributs

    private int id;
    private String nom;

    // Constructeur

    public Categorie(int id, String nom) {

        this.id = id;
        this.nom = nom;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    @Override
    public String toString() {
        return nom;
    }
}