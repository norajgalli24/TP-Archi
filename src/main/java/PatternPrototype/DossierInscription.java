package PatternPrototype;
import java.util.ArrayList;
import java.util.List;

public class DossierInscription implements Prototype<DossierInscription> {

    private String typeParcours;
    private String nomEtudiant;
    private List<Document> documents;

    // Constructeur principal : le dossier reçu est un MODELE
    public DossierInscription(String typeParcours, List<Document> documentsModeles) {
        this.typeParcours = typeParcours;
        this.nomEtudiant = "MODELE";
        this.documents = new ArrayList<>();
        for (Document d : documentsModeles) {
            this.documents.add(d.cloner());    // on stocke des CLONES, pas les originaux
        }
    }

    // Constructeur de copie : copie profonde, clonage polymorphique
    protected DossierInscription(DossierInscription autre) {
        this.typeParcours = autre.typeParcours;
        this.nomEtudiant = autre.nomEtudiant;
        this.documents = new ArrayList<>();    // nouvelle liste
        for (Document d : autre.documents) {
            this.documents.add(d.cloner());    // nouveau document (bon type, sans instanceof)
        }
    }

    @Override
    public DossierInscription cloner() {
        return new DossierInscription(this);
    }

    public void setNomEtudiant(String nomEtudiant) {
        this.nomEtudiant = nomEtudiant;
    }

    public void ajouterDocument(Document doc) {
        documents.add(doc);
    }

    public Document getDocument(int index) {
        return documents.get(index);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Dossier ").append(typeParcours)
                .append(" de ").append(nomEtudiant).append(" :\n");
        for (Document d : documents) {
            sb.append("   - ").append(d).append("\n");
        }
        return sb.toString();
    }
}
