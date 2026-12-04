import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        // Départements
        Departement info = new Departement(1, "Informatique", 25);
        Departement rh   = new Departement(2, "RH", 10);
        Departement fin  = new Departement(3, "Finance", 15);

        // Employés
        Employe e1 = new Employe(3, "Ali", "Ben Salah");
        Employe e2 = new Employe(1, "Sara", "Trabelsi");
        Employe e3 = new Employe(2, "Mohamed", "Karim");
        Employe e4 = new Employe(4, "Nour", "Haddad");

        AffectationHashMap gestion = new AffectationHashMap();

        System.out.println("=== 3.b Insertion de plusieurs couples Employé–Département ===");
        gestion.ajouterEmployeDepartement(e1, info);
        gestion.ajouterEmployeDepartement(e2, rh);
        gestion.ajouterEmployeDepartement(e3, fin);
        gestion.ajouterEmployeDepartement(e4, info);

        System.out.println("\n=== Affichage des affectations ===");
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n=== 3.c Tentative : affecter e1 (déjà affecté à Informatique) à RH ===");
        gestion.ajouterEmployeDepartement(e1, rh);
        // Observation : la HashMap refuse l'écrasement silencieux car on a un contrôle
        // containsKey. Même sans contrôle, put() aurait REMPLACÉ la valeur :
        // comportement à connaître !

        System.out.println("\n=== Liste des employés ===");
        gestion.afficherEmployes();

        System.out.println("\n=== Liste des départements (sans doublons) ===");
        gestion.afficherDepartements();

        System.out.println("\n=== Recherche employé e2 ===");
        System.out.println("Présent ? " + gestion.rechercherEmploye(e2));

        System.out.println("\n=== Recherche département Finance ===");
        System.out.println("Présent ? " + gestion.rechercherDepartement(fin));

        System.out.println("\n=== Suppression de l'affectation e4 ↔ Informatique ===");
        gestion.supprimerEmployeEtDepartement(e4, info);

        System.out.println("\n=== Suppression de l'employé e3 ===");
        gestion.supprimerEmploye(e3);

        System.out.println("\n=== Affectations restantes ===");
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n=== Tri des employés par identifiant (TreeMap) ===");
        TreeMap<Employe, Departement> triee = gestion.trierMap();
        for (var entry : triee.entrySet()) {
            System.out.println(entry.getKey() + "  →  " + entry.getValue());
        }
    }
}