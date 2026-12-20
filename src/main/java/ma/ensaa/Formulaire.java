package ma.ensaa;

import java.util.HashMap;
import java.util.Map;

public class Formulaire extends Document{
    private Map<String,String> champs;
    public Formulaire (Map<String,String>champs, String titre){
        super(titre);
        this.champs =  new HashMap<>(champs);
    }
    public Formulaire(Formulaire formulaire) {
        super(formulaire);
        this.champs = new HashMap<>(formulaire.champs);
    }
    public void remplirChamp(String cle, String valeur){
        champs.put(cle,valeur);
    }
    @Override
    public Formulaire cloner(){

        return new Formulaire(this);
    }
}
