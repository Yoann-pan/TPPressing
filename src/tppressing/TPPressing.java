/*
 * RONOT Matthieu
 * PANNETIER Yoann
 * Groupe EA
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author yoann
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        
        
        //Client c1 = new Client("BOB", "0987435634");
        //Client c2 = new Client("TREVOR", "0887427634");
        //Client c3 = new Client("JAmes", "0318635634");
        
        double[][] tab = {{8, 12, 14},{4, 4.2, 4.4},{3, 4.5, 5.25},{5, 5, 8}};   
        Etablissement etab = new Etablissement("Etablisement 1", tab);
        //etab.ajouter(c1, 'A', true);
        //etab.ajouter(c2,'B');
        //etab.ajouter(c3,'C', 1);
        //etab.ajouter(c1.getNom(), c1.getTel());
        //etab.ajouter(c2.getNom(), c2.getTel());
        //etab.ajouter(c3.getNom(), c3.getTel());
        
        Scanner sc = new Scanner(System.in);
        
        etab.depuisFichierClients();     //ON recupère les informations des fichiers
        etab.depuisFichierDepots();
        
        int choix = 1;
        
        while (choix !=0){
            System.out.println(" MENU :");
            System.out.println("1 : Déposer des vêtements");
            System.out.println("2 : Récupérer des vêtements");
            System.out.println("3 : Lister les dépôts d'un jour");
            System.out.println("4 : Lister les dépôts d'un client entre deux dates");
            System.out.println("5 : Afficher l'établissement");
            System.out.println("0 : Quitter");
            choix = sc.nextInt();
            sc.nextLine();
            
            switch (choix){
                case 1: 
                    etab.deposer();                                   //On dépose un vêtement
                    break;
                case 2:
                    etab.retirer();          // On récupère un vêtement
                    break;
                case 3:
                    System.out.print("Donner une date (aaaa-mm-jj) : ");     // On regarde les depots à une certaine date
                    String date1 = sc.nextLine();
                    LocalDate da1;
                    da1 = LocalDate.parse(date1);
                    etab.lister(da1);
                    break;
                case 4:
                    System.out.print("Nom du client : ");        // On regarde les dépots d'un client entre deux dates
                    String nom = sc.nextLine();
                    System.out.print("Numéro de téléphone : ");
                    String tel = sc.nextLine();
                    System.out.print("Donner une date de début (aaaa-mm-jj) : ");
                    String date2 = sc.nextLine();
                    LocalDate da2;
                    da2 = LocalDate.parse(date2);
                    System.out.print("Donner une date de fin (aaaa-mm-jj) : ");
                    String date3 = sc.nextLine();
                    LocalDate da3;
                    da3 = LocalDate.parse(date3);
                    etab.lister(nom, tel, da2, da3);
                    break;
                case 5:
                    etab.afficher();           // On affiche les info de l'etablissement
                    break;
                default:
                    break;   // 0 : on sort de la boucle
            
            }
        }
        
        
        
        
        etab.afficher();
        etab.versFichierClients();
        etab.versFichierDepots();     // On enregistre les info dans un fichier
        
        
    }
    
}
