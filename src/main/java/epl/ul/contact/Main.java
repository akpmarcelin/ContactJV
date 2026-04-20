/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epl.ul.contact;

/**
 *
 * @author celin
 */
import java.util.*;

public class Main {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static HashMap<String, Contact> mapContacts = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choix;
        do {
            // Affichage du menu principal
            System.out.println("\n1. Ajouter");
            System.out.println("2. Supprimer");
            System.out.println("3. Rechercher");
            System.out.println("4. Afficher");
            System.out.println("0. Quitter");

            try {
                choix = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
                choix = -1;
                continue;
            }

            try {
                switch (choix) {
                    case 1 -> ajouter(scanner);
                    case 2 -> supprimer(scanner);
                    case 3 -> rechercher(scanner);
                    case 4 -> afficher();
                    case 0 -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix invalide.");
                }
            } catch (ContactDejaExistantException | ContactIntrouvableException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Saisie invalide : " + e.getMessage());
            }

        } while (choix != 0);
    }
 //Génèrationd' une clé unique pour identifier un contact dans la map
    static String genererCle(String nom, String prenom) {
        return nom.toLowerCase() + "_" + prenom.toLowerCase();
    }

    static void ajouter(Scanner scanner) throws ContactDejaExistantException {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        System.out.print("Numéro : ");
        String numero = scanner.nextLine();
        
// Vérifions qu'aucun contact identique n'existe déjà
        String cle = genererCle(nom, prenom);
        if (mapContacts.containsKey(cle)) throw new ContactDejaExistantException(nom, prenom);

        Contact c = new Contact(nom, prenom, numero); // peut lancer IllegalArgumentException
        contacts.add(c);
        mapContacts.put(cle, c);
        System.out.println("Contact ajouté !");
    }

    static void supprimer(Scanner scanner) throws ContactIntrouvableException {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();

        String cle = genererCle(nom, prenom);
        Contact c = mapContacts.remove(cle);
        if (c == null) throw new ContactIntrouvableException(nom, prenom);

        contacts.remove(c);
        System.out.println("Contact supprimé !");
    }

    static void rechercher(Scanner scanner) throws ContactIntrouvableException {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();

        String cle = genererCle(nom, prenom);
        Contact c = mapContacts.get(cle);
        if (c == null) throw new ContactIntrouvableException(nom, prenom);

        System.out.println("Contact trouvé : " + c);
    }

    static void afficher() {
        if (contacts.isEmpty()) {
            System.out.println("Aucun contact enregistré.");
            return;
        }
        contacts.forEach(System.out::println);
    }
}
