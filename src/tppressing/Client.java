/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author yoann
 */
public class Client {
    private String nom;
    private String tel;
    private String email;
    
    public Client(String nom, String tel){    // Constructeur sans email du client
        this.nom = nom;
        this.tel = tel;
    }
    
    public Client(String nom, String tel, String email){   // Constructeur avec email
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
    
    @Override
    public String toString(){
        return "Nom : "+this.nom +", Telephone : "+ this.tel +", Email : "+ this.email;
    }
    
    public boolean placerApres(Client autre){            // Methode pour placer dans l'ordre deux clients
        
        if (this.nom.compareTo(autre.getNom())<0){
            return false;
        }
        
        else if (this.nom.compareTo(autre.getNom())==0){
            
            if (this.tel.compareTo(autre.getTel())<0){
                return false;
            }
            else {
                return true;
            }
        }
        
        else {
            return true;
        }
    }
    
    public String getNom(){
        return this.nom;
    }
    
    public String getTel(){
        return this.tel;
    }
    
    
    
    public String versFichier(){        // Mise en forme dans le fichier CLIENTS
        if (email==null){
            return nom + " : " + tel;
        }
        else {
            return nom + " : " + tel +" : "+ email;
        }
    }
}
