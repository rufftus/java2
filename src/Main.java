import metier.Lecteur;
import metier.Ouvrage;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    Scanner sc=new Scanner(System.in);
    System.out.println("Votre identifiant: ");
    String id=sc.nextLine();

    System.out.println("Votre mdp: ");
    String mdp=sc.nextLine();

    Lecteur lecteur=new Lecteur(id,mdp);
    System.out.println("Bonjour: "+ lecteur.getNom());


    System.out.println("1...Afficher votre profil");
    System.out.println("2...Afficher la liste de vos prets");
    int choix=sc.nextInt();
    if(choix==1){
        System.out.println("Votre profil");
        System.out.println(lecteur.getNom());
    }
    else
    {
        afficherPrets(lecteur);
    }
    }

    private static void afficherPrets(Lecteur lecteur) {
        System.out.println("Vos prets");
        List<Ouvrage> ouvrages=lecteur.chargerOuvrages();
        for(int i=0; i<ouvrages.size();i++){
            Ouvrage ouvrage = ouvrages.get(i);
            System.out.println(ouvrage.getTitre() +" "+ouvrage.getSupport());
        }
    }



}