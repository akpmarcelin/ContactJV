/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epl.ul.contact;

/**
 *
 * @author celin
 */
// Exception traitée quand on veux ajouter un contact qui existe déjà

public class ContactDejaExistantException extends Exception {
    public ContactDejaExistantException(String nom, String prenom) {
        super("Le contact " + nom + " " + prenom + " existe déjà.");
    }
}
