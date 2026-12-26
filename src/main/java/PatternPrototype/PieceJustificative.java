package PatternPrototype;

public class PieceJustificative extends Document {

    private String formatAttendu;
    private boolean fournie = false;

    public PieceJustificative(String titre, String formatAttendu) {
        super(titre);
        this.formatAttendu = formatAttendu;
    }

    protected PieceJustificative(PieceJustificative autre) {
        super(autre);
        this.formatAttendu = autre.formatAttendu;
        this.fournie = autre.fournie;
    }

    @Override
    public PieceJustificative cloner() {
        return new PieceJustificative(this);
    }

    public void marquerFournie() {
        this.fournie = true;
    }

    @Override
    public String toString() {
        return "PieceJustificative[" + titre + ", format=" + formatAttendu
                + ", fournie=" + fournie + "]";
    }
}