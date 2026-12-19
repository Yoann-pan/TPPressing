/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.time.LocalDateTime;

/**
 *
 * @author yoann
 */
public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD){  // Constructeur
        this.num=num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
    }
    
    @Override
    public String toString(){
        return "Depot "+ this.num +": "+ client.toString() +", "+ prest.toString()+", "+ this.prix +", "+ this.dateD;
    }
    
    public LocalDateTime getdateD(){
        return this.dateD;
    }
    
    public Client getClient(){
        return this.client;
    }

    public boolean estRetire(){
        return this.dateR != null;
    }

    public void retirer(){
        this.dateR = LocalDateTime.now();
    }
    
    public void setDateR(LocalDateTime dateR){
        this.dateR = dateR;
    }
    
    public String versFichier(){    // Mise ne forme d'un depot dans le fichier des depots
        
        String sep = System.lineSeparator();

        String ligne1 = this.num + " : " + this.dateD;
        if (this.dateR != null){   // pas encore récupéré : on n'écrit pas la 2ème date
            ligne1 += " : " + this.dateR;
        }

        String ligne2 = this.client.getNom() + " : " + this.client.getTel();

        String ligne3 = this.prest.versFichier() + " : " + this.prix;

        return ligne1 + sep + ligne2 + sep + ligne3;
    }
    
}
