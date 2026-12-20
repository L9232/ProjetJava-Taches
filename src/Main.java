import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionnaireTaches gestionnaire = new GestionnaireTaches();
        Scanner scanner = new Scanner(System.in);
        boolean actif = true;

        while (actif) {
            System.out.println("\n1. Ajouter  2. Lister  3. Terminer  0. Quitter");
            System.out.print("Choix : ");
            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> { System.out.print("Titre : "); gestionnaire.ajouter(scanner.nextLine().trim()); }
                case "2" -> {
                    List<Tache> liste = gestionnaire.lister();
                    for (int i = 0; i < liste.size(); i++) System.out.println(i + " - " + liste.get(i));
                }
                case "3" -> {
                    System.out.print("Index : ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine().trim());
                        if (!gestionnaire.marquerTerminee(idx)) System.out.println("Index invalide.");
                    } catch (NumberFormatException e) { System.out.println("Saisie invalide."); }
                }
                case "0" -> actif = false;
                default -> System.out.println("Option inconnue.");
            }
        }
        scanner.close();
    }
}
