package PatternPrototype;

public class Reglement extends Document {

    private String version;
    private boolean luEtApprouve = false;

    public Reglement(String titre, String version) {
        super(titre);
        this.version = version;
    }

    protected Reglement(Reglement autre) {
        super(autre);
        this.version = autre.version;
        this.luEtApprouve = autre.luEtApprouve;
    }

    @Override
    public Reglement cloner() {
        return new Reglement(this);
    }

    public void approuver() {
        this.luEtApprouve = true;
        this.signe = true;                     // approuver => aussi signé
    }

    @Override
    public String toString() {
        return "Reglement[" + titre + ", v" + version
                + ", signe=" + signe + ", luEtApprouve=" + luEtApprouve + "]";
    }
}
