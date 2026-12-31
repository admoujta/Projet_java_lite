package jdbcfirstclass.projet.model;

public class utilisateur {

    // Attributs

    private int id;
    private String email;
    private String mdp;

    // Constructeur

    public utilisateur(int id, String email, String motDePasse) {

        this.id = id;
        this.email = email;
        this.mdp = motDePasse;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getMotDePasse() {
        return mdp;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMotDePasse(String motDePasse) {
        this.mdp = motDePasse;
    }
}