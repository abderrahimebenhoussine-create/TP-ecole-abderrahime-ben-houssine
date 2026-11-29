package ecole;

public class Main {
    public static void main(String[] args) {
        
        Etudiant etudiant1 = new Etudiant("Ben Ali", "Sami", "sami.benali@ecole.tn", "ETU-2026-01", 5);
        etudiant1.ajouterNote(15.5);
        etudiant1.ajouterNote(17.0);
        etudiant1.ajouterNote(14.5);

        Etudiant etudiant2 = new Etudiant("Trabelsi", "Nour", "nour.trabelsi@ecole.tn", "ETU-2026-02", 5);
        etudiant2.ajouterNote(18.0);
        etudiant2.ajouterNote(16.5);

        Enseignant enseignant1 = new Enseignant("Mansouri", "Karim", "karim.mansouri@ecole.tn", "Programmation Java", 42);
        Enseignant enseignant2 = new Enseignant("Gharbi", "Amira", "amira.gharbi@ecole.tn", "Bases de données", 36);

        Personne[] personnes = { etudiant1, etudiant2, enseignant1, enseignant2 };

        for (Personne p : personnes) {
            System.out.println("************************************");
            p.afficherInfos1();
        }
        System.out.println("**********************************");
    }
}