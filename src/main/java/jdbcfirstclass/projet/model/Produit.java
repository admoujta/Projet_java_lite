package jdbcfirstclass.projet.model;

public class Produit {

    // Attributs

    private int id;
    private String nom;
    private double prix;
    private int quantite;
    private int categorieId;
    private String categorieNom;

    // Constructeur

    public Produit(int id, String nom, double prix,
                   int quantite, int categorieId) {

        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.categorieId = categorieId;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public int getCategorieId() {
        return categorieId;
    }

    public String getCategorieNom() {
        return categorieNom;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public void setCategorieId(int categorieId) {
        this.categorieId = categorieId;
    }

    public void setCategorieNom(String categorieNom) {
        this.categorieNom = categorieNom;
    }
}