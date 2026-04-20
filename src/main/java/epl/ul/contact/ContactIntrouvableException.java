/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epl.ul.contact;

/**
 *
 * @author celin
 */
// Exception traitée quand un contact recherché ou à supprimer est introuvable
public class ContactIntrouvableException extends Exception {
    public ContactIntrouvableException(String nom, String prenom) {
        super("Le contact " + nom + " " + prenom + " est introuvable.");
    }
}