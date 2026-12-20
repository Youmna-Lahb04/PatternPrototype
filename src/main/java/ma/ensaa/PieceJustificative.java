package ma.ensaa;

import java.util.HashMap;

public class PieceJustificative extends Document{
    private String formatAttendu;
    private boolean fournie;
    public PieceJustificative(String formatAttendu, boolean fournie,String titre){
        super(titre);
        this.formatAttendu = formatAttendu;
        this.fournie = false;
    }
    public PieceJustificative(PieceJustificative pieceJustificative) {
        super(pieceJustificative);
        this.formatAttendu=pieceJustificative.formatAttendu;
        this.fournie=pieceJustificative.fournie;
    }
    public void marquerFournie(){
        this.fournie = true;
    }
    @Override
    public Document cloner(){
        return new PieceJustificative(this);
    }

}
