/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import static java.lang.Integer.parseInt;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author yoann
 */
public class Etablissement {
    
    private String nom;
    private int nbreClients=0;
    private int nbreDepots=0;
    private Client[] tabClients = new Client[MAX_CLIENTS];
    private Depot[] tabDepots = new Depot[MAX_DEPOTS];
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 10; 
    private static final int MAX_DEPOTS = 10;  
    private static final String FICH_CLIENTS = "fichierClients.txt";
    private static final String FICH_DEPOTS = "fichierDepots.txt";
    static final Scanner sc = new Scanner(System.in);
    
    public Etablissement(String nom, double[][] tabTarifs){    // Constructeur
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        
    }
    
    public void afficher(){         // Affiche les informations de l'etablissement
        System.out.println(this.nom);
        System.out.println("Nombre CLIENTS = "+ nbreClients+"| Nombre DEPOTS= "+ nbreDepots);
        int i;
        System.out.print("Tableau client : ");
        System.out.println("");
        for (i=0; i<tabClients.length; i++){
            System.out.print(tabClients[i]+" |");
            System.out.println("");
        }
        
        for (i=0; i<tabDepots.length; i++){
            System.out.print(tabDepots[i]+" |");
            System.out.println("");
        }
        
        int j;
        for (i=0; i<4; i++){
            for (j=0; j<3; j++){
                System.out.print(tabTarifs[i][j]+" ");
            }
            System.out.println("");
        }
        
        System.out.println("MAX CLIENTS = "+MAX_CLIENTS);
        System.out.println("MAX DEPOTS = "+MAX_DEPOTS);
    }
    
    public Client ajouter(String nom, String tel){   // Ajoute un client dans le tableau des clients
        Client client= new Client(nom,tel);
        int i=1;
        if (nbreClients==0){
            tabClients[0]=client;
        }
        else if (this.nbreClients==this.MAX_CLIENTS){
            return null;
        }
        else {
            while (i<=nbreClients && client.placerApres(tabClients[nbreClients-i])==false){
                tabClients[nbreClients-i+1]=tabClients[nbreClients-i];
                i++;
            }
            tabClients[nbreClients-i+1]=client;
        }
        nbreClients++;
        return client;
    }
    
    public Client ajouter(String nom, String tel, String email){  // Pareil mais le client a un email
        Client client= new Client(nom,tel,email);
        
        int i=1;
        if (nbreClients==0){
            tabClients[0]=client;
        }
        else if (this.nbreClients==this.MAX_CLIENTS){
            return null;
        }
        else {
            while (i<=nbreClients && client.placerApres(tabClients[nbreClients-i])==false){
                tabClients[nbreClients-i+1]=tabClients[nbreClients-i];
                i++;
            }
            tabClients[nbreClients-i+1]=client;
        }
        
        nbreClients++;
        return client;
    }
    
    public Client rechercher(String nom, String tel){  // On recherche un client en donnant sont nom et son numero de tel
        int i;
        for (i=0; i<nbreClients; i++){
            if (nom.compareTo(tabClients[i].getNom())==0 && tel.compareTo(tabClients[i].getTel())==0){
                return tabClients[i];
            }
        }
        return null;
    }
    
    public double ajouter(Client client, char categorie, boolean repassage){    // On ajoute un depot dans le tableau des depots pour une PRESTATION EXPRESS
        
        PrestationExpress prest= new PrestationExpress(categorie, repassage);
        double prix;
        prix = prest.nettoyage(this.tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
        Depot depot = new Depot(this.nbreDepots+1, client, prest, prix, dateD);
        
        int i=1;
        if (nbreDepots==0){
            tabDepots[0]=depot;
        }
        else if (this.nbreDepots==this.MAX_DEPOTS){
            return 0;
        }
        else {
            while (i<=nbreDepots && dateD.isAfter(tabDepots[nbreDepots-i].getdateD())==false){
                tabDepots[nbreDepots-i+1]=tabDepots[nbreDepots-i];
                i++;
            }
            tabDepots[nbreDepots-i+1]=depot;
        }
        
        nbreDepots++;
        return prix;
    }
    
    public double ajouter(Client client, char categorie){    // Pareil mais c'est une PRESTATION STANDARD
        
        PrestationStandard prest= new PrestationStandard(categorie);
        double prix;
        prix = prest.nettoyage(this.tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
        Depot depot = new Depot(this.nbreDepots+1, client, prest, prix, dateD);
        
        int i=1;
        if (nbreDepots==0){
            tabDepots[0]=depot;
        }
        else if (this.nbreDepots==this.MAX_DEPOTS){
            return 0;
        }
        else {
            while (i<=nbreDepots && dateD.isAfter(tabDepots[nbreDepots-i].getdateD())==false){
                tabDepots[nbreDepots-i+1]=tabDepots[nbreDepots-i];
                i++;
            }
            tabDepots[nbreDepots-i+1]=depot;
        }
        
        nbreDepots++;
        return prix;
    }
    
    public double ajouter(Client client, char categorie, int typeTache){  // Pareil avec une PRESTATION INTENSiVE
        
        PrestationIntensive prest= new PrestationIntensive(categorie, typeTache);
        double prix;
        prix = prest.nettoyage(this.tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
        Depot depot = new Depot(this.nbreDepots+1, client, prest, prix, dateD);
        
        int i=1;
        if (nbreDepots==0){
            tabDepots[0]=depot;
        }
        else if (this.nbreDepots==this.MAX_DEPOTS){
            return 0;
        }
        else {
            while (i<=nbreDepots && dateD.isAfter(tabDepots[nbreDepots-i].getdateD())==false){
                tabDepots[nbreDepots-i+1]=tabDepots[nbreDepots-i];
                i++;
            }
            tabDepots[nbreDepots-i+1]=depot;
        }
        
        nbreDepots++;
        return prix;
    }
    
    public void versFichierClients() throws IOException{    // On creee un fichier qui va enregistrer les clients
        FileWriter fich = new FileWriter(FICH_CLIENTS);
        for (int i=0; i<nbreClients; i++){
            Client c = tabClients[i];
            String ligne = c.versFichier();
            fich.write(ligne+System.lineSeparator());
        }
        fich.close();
    }
    
    public void depuisFichierClients() throws FileNotFoundException, IOException{  // On lit le fichier des clients et on creer un tableau clients
        FileReader fich = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fich);
        String ligne = br.readLine();
        nbreClients=0;
        
        while (ligne!=null){
            Client c;
            String[] tab = ligne.split(" : ");
            if (tab.length==2){
                c=new Client(tab[0], tab[1]);
            }
            else {
                c=new Client(tab[0], tab[1], tab[2]);
            }
            
            tabClients[nbreClients] = c;
            nbreClients++;
            ligne = br.readLine();
            
        }
        br.close();
    }
    
    public void deposer(){        //On depose un vetement
        String nom, tel;
        double prix;
        System.out.println("Entrez votre nom : ");
        nom = sc.nextLine();
        System.out.println("Entrez votre telephone : ");
        tel = sc.nextLine();
        Client client;
        if (rechercher(nom, tel)==null){            // On regarde si le client existe deja
            client = ajouter(nom, tel);
            if (client == null){
            System.out.println("Tableau de clients plein.");
            return;   
        }
        }
        else {
            client = rechercher(nom, tel);
        }
        if (nbreDepots == MAX_DEPOTS){
            System.out.println("Tableau de dépôts plein.");
            return;
        }
        
        String pres;
        char cat;
        System.out.print("Type de categorie de vêtement (A, B, C): ");
        cat = sc.next().charAt(0);
        sc.nextLine();
        System.out.print("Type de prestation (PExpress, PStandard, PIntensive): ");
        pres = sc.nextLine();
        
        if (pres.equals("PExpress")){
            boolean rep;
            System.out.print("Repassage (true, false) ? ");
            rep = sc.nextBoolean();
            
            prix = ajouter(client, cat, rep);
            System.out.println("Prix = "+prix);
            
        }
        
        else if (pres.equals("PStandard")){
            prix = ajouter(client, cat);
            System.out.println("Prix = "+prix);
        }
        
        else {
            int typeTache;
            System.out.print("type de tache (1, 2, 3, 4) ? ");
            typeTache = sc.nextInt();
            prix = ajouter(client, cat, typeTache);
            System.out.println("Prix = "+prix);
        }
    }
    
    public void retirer(){    // ON recupere un vetement
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        sc.nextLine();
        System.out.print("Numéro de téléphone : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        
        if (client == null){
            System.out.println("Client inconnu.");
            return;
        }
        
        int nb = 0;
        for (int i=0; i<nbreDepots; i++){
            Depot d = tabDepots[i];
            if (d.getClient().getNom().equals(nom) && d.getClient().getTel().equals(tel) && d.estRetire()==false){
                System.out.println(d);
                d.retirer();
                nb++;
            }
        }
        
        if (nb==0){
            System.out.println("Pas de vêtement pour le client");
        }
        
    }
    
    public void lister(LocalDate dateD){     // On regarde tout les depot sur un jour
        int nb = 0;
        for (int i=0; i<nbreDepots; i++){
            if (tabDepots[i].getdateD().toLocalDate().equals(dateD)){
                System.out.println(tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0){
            System.out.println("Aucun dépôt à cette date.");
        }
    }
    
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin){  // On regarde les depot d'un client entre deux date
        int nb = 0;
        for (int i=0; i<nbreDepots; i++){
            if (tabDepots[i].getdateD().toLocalDate().isBefore(dateDeb)==false && tabDepots[i].getdateD().toLocalDate().isAfter(dateFin)==false){
                if (tabDepots[i].getClient().getNom().equals(nom) && tabDepots[i].getClient().getTel().equals(tel)){
                    System.out.println(tabDepots[i]);
                    nb++;
                }
            }
        }
        if (nb == 0){
            System.out.println("Aucun dépôt à cette période.");
        }
    }
    
    public void versFichierDepots() throws IOException{   // On creer un fichier depot qui enregistre les info sur les depots
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        for (int i=0; i<nbreDepots; i++){
            Depot d = tabDepots[i];
            String ligne = d.versFichier();
            fich.write(ligne+System.lineSeparator());
        }
        fich.close();
    }
    
    public void depuisFichierDepots() throws FileNotFoundException, IOException{  // On lit le fichier depot et on creer un tableau de depots
        FileReader fich = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fich);
        String ligne = br.readLine();
        nbreDepots=0;
        
        while (ligne!=null){
            Depot d;
            String[] tab1 = ligne.split(" : ");           // On regarde la 1er ligne d'info du depot
            int num = Integer.parseInt(tab1[0]);
            LocalDateTime dateD = LocalDateTime.parse(tab1[1]);
            String[] tab2 = br.readLine().split(" : ");    // Pareil avec la 2eme ligne
            Client c = rechercher(tab2[0], tab2[1]);
            String[] tab3 = br.readLine().split(" : ");    // Pareil avec la 3eme ligne
            char cat = tab3[0].charAt(0);
            Prestation prest;
            if (tab3.length == 2){            // On regarde quel type de prestation c'est en se basant sur les info de la 3eme ligne
                prest = new PrestationStandard(cat);
            } else if (tab3[1].equals("true") || tab3[1].equals("false")){
                prest = new PrestationExpress(cat, Boolean.parseBoolean(tab3[1]));
            } else {
                prest = new PrestationIntensive(cat, Integer.parseInt(tab3[1]));
            }
            
            double prix;
            prix = Double.parseDouble(tab3[tab3.length-1]);
            
            d=new Depot(num, c, prest, prix, dateD);
            
            if (tab1.length==3){
                d.setDateR(LocalDateTime.parse(tab1[2]));
            }
            
            tabDepots[nbreDepots]=d;
            nbreDepots++;
            
            ligne = br.readLine();
        }
        br.close();
    }
}
