package PatternPrototype;

import java.util.HashMap;
import java.util.Map;

public class Formulaire extends Document {

    private Map<String, String> champs = new HashMap<>();

    public Formulaire(String titre) {
        super(titre);
    }

    // Constructeur de copie : copie PROFONDE de la Map
    protected Formulaire(Formulaire autre) {
        super(autre);                          // copie titre et signe
        this.champs = new HashMap<>(autre.champs); // nouvelle Map, pas la même référence
    }

    @Override
    public Formulaire cloner() {               // type de retour covariant
        return new Formulaire(this);
    }

    public void remplirChamp(String cle, String valeur) {
        champs.put(cle, valeur);
    }

    @Override
    public String toString() {
        return "Formulaire[" + titre + ", signe=" + signe + ", champs=" + champs + "]";
    }
}
