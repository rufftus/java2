package metier;


import java.util.ArrayList;
import java.util.List;

public class Lecteur {
    String nom;
    String identifiant;
    String mdp;
    List<Ouvrage> ouvrages;


    private void chargerProfil(){
        String n="Paul Auchon";
        setNom(n);
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public String getNom(){
        return this.nom;
    }

    public void setMdp(String mdp){
        this.mdp=mdp;
    }

    public String getMdp(){
        return this.nom;
    }




    public void setIdentifiant(String identifier){
        this.identifiant=identifier;
    }

    public void setOuvrage(){
        this.ouvrages=new ArrayList<Ouvrage>();
    }

    public Lecteur(String id, String mdp) {
        setIdentifiant(id);
        setMdp(mdp);
        setOuvrage();
        chargerProfil();
    }

    public List<Ouvrage> chargerOuvrages(){
        Ouvrage ouvrage;

        ouvrage= new Ouvrage("Les miserables", "Livre");
        this.ouvrages.add(ouvrage);

        ouvrage= new Ouvrage("Game of thrones", "DVD");
        this.ouvrages.add(ouvrage);

        ouvrage= new Ouvrage("Suites de Bach", "CD");
        this.ouvrages.add(ouvrage);

        return ouvrages;

    }
}


