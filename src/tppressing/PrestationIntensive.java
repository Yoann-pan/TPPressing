/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author yoann
 */
public class PrestationIntensive extends PrestationStandard{
    
    private int typeTache;
    private static final double[] MAJORATIONS = {0.1, 0.2, 0.3, 0.4};
    
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache = typeTache;
    }
    
    @Override
    public String toString(){
        return super.toString();
    }
    
    @Override
    public double lavage(double[][] tabTarifs){
        return super.lavage(tabTarifs);
    }
    
    @Override
    public double detachage(double[][] tabTarifs){
        
        return super.detachage(tabTarifs);
    }
    
    @Override
    public double sechage(double[][] tabTarifs){
        return super.sechage(tabTarifs);
    }
    
    @Override
    public double repassage(double[][] tabTarifs){
        return super.repassage(tabTarifs);
    }
    
    @Override
    public double nettoyage(double[][]tabTarifs){  // Prix total
        double prix;
        if (this.typeTache==1){
            prix = lavage(tabTarifs)*(1+MAJORATIONS[0]) + sechage(tabTarifs) + repassage(tabTarifs) + detachage(tabTarifs)*(1+MAJORATIONS[0]);
        }
        else if (this.typeTache==2){
            prix = lavage(tabTarifs)*(1+MAJORATIONS[1]) + sechage(tabTarifs) + repassage(tabTarifs) + detachage(tabTarifs)*(1+MAJORATIONS[1]);
        }
        else if (this.typeTache==3){
            prix = lavage(tabTarifs)*(1+MAJORATIONS[2]) + sechage(tabTarifs) + repassage(tabTarifs) + detachage(tabTarifs)*(1+MAJORATIONS[2]);
        }
        else if (this.typeTache==4) {
            prix = lavage(tabTarifs)*(1+MAJORATIONS[3]) + sechage(tabTarifs) + repassage(tabTarifs) + detachage(tabTarifs)*(1+MAJORATIONS[3]);
        }
        else {
            return 0;
        }
        return prix;
    }
    
    @Override
    public String versFichier(){
        return super.versFichier() + " : " + this.typeTache;
    }
}
