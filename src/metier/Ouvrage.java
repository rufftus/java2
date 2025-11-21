package metier;

public class Ouvrage {
    public String titre;
    public String support;

    private void setTitre(String titre){
        this.titre=titre;
    }

    public String getTitre(){
        return this.titre;
    }

    private void setSupport(String support){
        this.support=support;
    }

    public String getSupport(){
        return this.support;
    }

    public Ouvrage(String titre, String support){
        setTitre(titre);
        setSupport(support);
    }


}
