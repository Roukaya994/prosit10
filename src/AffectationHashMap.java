import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {

    // Clé = Employe, Valeur = Departement
    // Un employé ne peut être affecté qu'à un seul département (clé unique)
    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    // 2. Affectation d'un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (e == null || d == null) {
            System.out.println("Employé ou département null : affectation impossible.");
            return;
        }
        if (affectations.containsKey(e)) {
            Departement existant = affectations.get(e);
            System.out.println("⚠ L'employé " + e.getNom() +
                    " est déjà affecté au département '" + existant.getNomDepartement() +
                    "'. Affectation vers '" + d.getNomDepartement() + "' ignorée.");
            return;
        }
        affectations.put(e, d);
        System.out.println("✔ " + e.getNom() + " affecté à " + d.getNomDepartement());
    }

    // 3.a Affichage des affectations
    public void afficherEmployesEtDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation enregistrée.");
            return;
        }
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + "  →  " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé
    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null) {
            System.out.println("✔ Employé " + e.getNom() + " supprimé.");
        } else {
            System.out.println("✘ Employé introuvable.");
        }
    }

    // 5. Suppression d'une affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        Departement actuel = affectations.get(e);
        if (actuel != null && actuel.equals(d)) {
            affectations.remove(e);
            System.out.println("✔ Affectation " + e.getNom() + " → " + d.getNomDepartement() + " supprimée.");
        } else {
            System.out.println("✘ Aucune affectation correspondante trouvée.");
        }
    }

    // 6. Affichage de la liste des employés
    public void afficherEmployes() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun employé.");
            return;
        }
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Affichage de la liste des départements
    public void afficherDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun département.");
            return;
        }
        // On évite les doublons : un département peut être partagé par plusieurs employés
        List<Departement> dejaVus = new ArrayList<>();
        for (Departement d : affectations.values()) {
            if (!dejaVus.contains(d)) {
                dejaVus.add(d);
                System.out.println(d);
            }
        }
    }

    // 8. Recherche d'un employé
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Recherche d'un département
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés selon leur identifiant
    public TreeMap<Employe, Departement> trierMap() {
        // TreeMap trie automatiquement les clés grâce à Comparable (compareTo sur id)
        TreeMap<Employe, Departement> triee = new TreeMap<>(affectations);
        return triee;
    }
}