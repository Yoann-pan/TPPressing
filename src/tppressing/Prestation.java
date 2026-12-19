/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author yoann
 */
public abstract class Prestation {
    
    private char categorie;            // A=leger, B=moyen, C=lourd
    
    public Prestation(char categorie){   // Un constructeur n'est pas abstrait
        this.categorie=categorie;
    }
    
    @Override
    public String toString(){             // Non abstrait, car catégorie est commun à toutes les prestations
        return String.valueOf(this.categorie);
    }
    
    public double lavage(double[][] tabTarifs){  // Non abstrait, le prix du lavage se lit dans le tableau des tarifs, comme toutes les prestations
        double prix;
        if (this.categorie=='A'){
            prix = tabTarifs[0][0];
        }
        else if (this.categorie=='B'){
            prix = tabTarifs[0][1];
        }
        else {
            prix = tabTarifs[0][2];
        }
        return prix;
    }
    
    public double sechage(double[][] tabTarifs){   // Non abstraite, même raison que la méthode lavage
        double prix;
        if (this.categorie=='A'){
            prix = tabTarifs[1][0];
        }
        else if (this.categorie=='B'){
            prix = tabTarifs[1][1];
        }
        else {
            prix = tabTarifs[1][2];
        }
        return prix;
    }
    
    public double detachage(double[][] tabTarifs){   // Non abstraite, même raison
        double prix;
        if (this.categorie=='A'){
            prix = tabTarifs[2][0];
        }
        else if (this.categorie=='B'){
            prix = tabTarifs[2][1];
        }
        else {
            prix = tabTarifs[2][2];
        }
        return prix;
    }
    
    public double repassage(double[][] tabTarifs){    // Non abstraite, calcul commun qui est redéfinie seulement dans PrestationExpress
        double prix; 
        if (this.categorie=='A'){
            prix = tabTarifs[3][0];
        }
        else if (this.categorie=='B'){
            prix = tabTarifs[3][1];
        }
        else {
            prix = tabTarifs[3][2];
        }
        return prix;
    }
    
    public abstract double nettoyage(double[][]tabTarifs);   // abstraite car la méthode dépend des phases incluses, qui change selon les prestations

    
    public String versFichier(){
        return String.valueOf(this.categorie);
    }
}
