/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etudiant;

/**
 *
 * @author freecoin
 */
public class Etudiant {
    private String nom;
    private int note;
    
    public Etudiant(String _nom, int _note){
        this.nom = _nom;
        this.note = _note;
    }
    
    public String getNom(){
        return nom;
    }
    public void setNom(String _nom){
        this.nom = _nom;
    }
    
    public int getNote(){
        return note;
    }
    public void setNote(int _note){
        this.note = _note;
    }
    
    //Methode d'affichage
    public void Afficher(){
        System.out.println("L'etudiant " + this.getNom() + " a eu une note de : " + this.getNote());
    }
}
