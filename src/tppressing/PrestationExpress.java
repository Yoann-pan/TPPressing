/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author yoann
 */
public class PrestationExpress extends Prestation{
    
    private boolean repassage;
    
    public PrestationExpress(char categorie, boolean repassage) { // Constructeur
        super(categorie);
        this.repassage=repassage;
    }
    
    @Override
    public String toString(){
        return super.toString();
    }
    
    @Override
    public double repassage(double[][] tabTarifs){  // Prix du repassage
        if (this.repassage==true){
            return super.repassage(tabTarifs);
        }
        else {
            return 0;
        }
    }
    
    @Override
    public double lavage(double[][] tabTarifs){   // Prix du lavage 
        return super.lavage(tabTarifs);
    }
    
    @Override
    public double sechage(double[][] tabTarifs){  // Prix du sechage
        return super.sechage(tabTarifs);
    }
    
    @Override
    public double nettoyage(double[][]tabTarifs){  //Prix total
        double prix;
        prix = lavage(tabTarifs) + sechage(tabTarifs) + repassage(tabTarifs);
        return prix;
    }
    
    @Override
    public String versFichier(){  // C'est pour la mise en forme dans la methode "versFichier()" dans depot
        return super.versFichier() + " : " + this.repassage;
    }
}
