import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;

    public Employe() {}
    public Employe(int id, String nom, String prenom) {
        this.id = id; this.nom = nom; this.prenom = prenom;
    }

    // --- Getters / Setters ---
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    // --- Contrat HashMap : unicité par id ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return id == employe.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // --- Contrat TreeMap : ordre total par id ---
    @Override
    public int compareTo(Employe other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "', prenom='" + prenom + "'}";
    }
}