package ma.ensaa;

import java.util.ArrayList;
import java.util.List;

public class DossierInscription implements Prototype<DossierInscription>{
    private String typeParcours;
    private String nomEtudiant;
    private List<Document> documents;
    public DossierInscription(String typeParcours, List<Document> documents) {
        this.typeParcours = typeParcours;
        this.nomEtudiant="MODELE";
        this.documents= new ArrayList<>();
        for(Document document: documents){
            this.documents.add(document.cloner());
        }
    }
    public DossierInscription(DossierInscription dossierInscription){
        this.typeParcours=dossierInscription.typeParcours;
        this.nomEtudiant=dossierInscription.nomEtudiant;
       this.documents= new ArrayList<>();
        for(Document document: dossierInscription.documents){
            this.documents.add(document.cloner());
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
        documents.add(doc.cloner());
    }
    public Document getDocument(int index) {
        return documents.get(index);
    }
    @Override
    public String toString() {
        return "Dossier : " +typeParcours + "\nEtudiant : " + nomEtudiant+ "\nDocuments : " +documents;
    }
}
