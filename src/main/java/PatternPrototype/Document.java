package PatternPrototype;

public abstract class Document implements Prototype<Document> {

    protected String titre;
    protected boolean signe = false;

    // Constructeur principal
    protected Document(String titre) {
        this.titre = titre;
    }

    // Constructeur de copie (protected : réservé aux sous-classes)
    protected Document(Document autre) {
        this.titre = autre.titre;
        this.signe = autre.signe;
    }

    @Override
    public abstract Document cloner();

    public String getTitre() { return titre; }
    public boolean isSigne() { return signe; }
}
