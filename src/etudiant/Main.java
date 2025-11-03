/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package etudiant;

/**
 *
 * @author freecoin
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Etudiant etudiant1 = new Etudiant("Luc",12);
        etudiant1.Afficher();
        /*System.out.println("L'etudiant " + etudiant1.getNom() + " a obtenu une "
                + "note de : "+ etudiant1.getNote());*/
        
        Etudiant etudiant2 = new Etudiant ("Free",15);
        etudiant2.Afficher();
        
        /*System.out.println("L'etudiant "+ etudiant2.getNom() + " a obtenu une "
                + "note de : "+ etudiant2.getNote());*/
        
        etudiant1.setNote(18);
        etudiant1.Afficher();
        /*System.out.println("Une erreur de note s'est produite. Voici la vrais "
                + "note de "+ etudiant1.getNom()+ " : "+ etudiant1.getNote());*/
    }
    
}
