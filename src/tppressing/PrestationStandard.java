/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author yoann
 */
public class PrestationStandard extends Prestation{
    
    public PrestationStandard(char categorie){
        super(categorie);
        
    }
    
    @Override
    public String toString(){
        return super.toString();
    }
    
    @Override
    public double detachage(double[][] tabTarifs){
        
        return super.detachage(tabTarifs);
    }
    
    @Override
    public double lavage(double[][] tabTarifs){
        return super.lavage(tabTarifs);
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
        prix = lavage(tabTarifs) + sechage(tabTarifs) + repassage(tabTarifs) + detachage(tabTarifs);
        return prix;
    }
}
