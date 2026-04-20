/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package epl.ul.contact;

/**
 *
 * @author celin
 */
public class Contact {
    private String nom;
    private String prenom;
    private String numero;

    public Contact(String nom, String prenom, String numero) {
        if (nom == null || nom.isBlank())    throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        if (prenom == null || prenom.isBlank()) throw new IllegalArgumentException("Le prénom ne peut pas être vide.");
        if (numero == null || !numero.matches("(70|71|77|90|91|92|93|98|99)\\d{6}")) // Pour la validation du numéro pour l'instant togolais
    throw new IllegalArgumentException("Numéro invalide. Ex: 90123456");
        this.nom = nom;
        this.prenom = prenom;
        this.numero = numero;
    }
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return nom + " " + prenom + " : " + numero;
    }
}