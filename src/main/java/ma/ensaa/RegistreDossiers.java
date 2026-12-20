package ma.ensaa;

import java.util.HashMap;
import java.util.Map;

public class RegistreDossiers {
    private Map<String, DossierInscription> modeles;
    public RegistreDossiers() {
        modeles = new HashMap<>();
    }
    public void enregistrerModele(String cle, DossierInscription modele) {
        modeles.put(cle, modele.cloner());
    }
    public DossierInscription retirerDossier(String cle, String nomEtudiant) {
        if (!modeles.containsKey(cle)) {
            throw new IllegalArgumentException("Modèle inexistant !");
        }
        DossierInscription dossier = modeles.get(cle).cloner();
        dossier.setNomEtudiant(nomEtudiant);
        return dossier;
    }
}
