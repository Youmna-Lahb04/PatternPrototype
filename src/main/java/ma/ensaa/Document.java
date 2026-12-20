package ma.ensaa;

public abstract class Document implements Prototype<Document>{
    protected String titre;
    protected Boolean signe;
    public Document(String titre) {
        this.titre = titre;
        this.signe = false;
    }
    protected Document(Document document) {
        this.titre = document.titre;
        this.signe = document.signe;
    }
    @Override
    public abstract Document cloner();

}
