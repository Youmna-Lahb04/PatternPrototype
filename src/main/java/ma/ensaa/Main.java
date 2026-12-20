package ma.ensaa;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        RegistreDossiers registre = new RegistreDossiers();
        Map<String, String> champs = new HashMap<>();
        champs.put("Nom", "");
        champs.put("Prenom", "");

        DossierInscription licence = new DossierInscription("LICENCE", Arrays.asList(
                new Formulaire(champs, "Fiche inscription"),
                new Reglement("2026", false, "Reglement interieur"),
                new PieceJustificative("PDF", false, "Copie CIN")
        ));

        DossierInscription master = new DossierInscription("MASTER", Arrays.asList(
                new Formulaire(champs, "Fiche Master"),
                new Reglement("2026", false, "Charte de recherche"),
                new PieceJustificative("PDF", false, "Releve de notes")
        ));

        // Enregistrement des modèles
        registre.enregistrerModele("LICENCE", licence);
        registre.enregistrerModele("MASTER", master);

        // Retrait des dossiers
        DossierInscription amina = registre.retirerDossier("LICENCE", "Amina");
        DossierInscription youssef = registre.retirerDossier("LICENCE", "Youssef");
        DossierInscription karim = registre.retirerDossier("MASTER", "Karim");

        // Modification du dossier d'Amina
        ((Formulaire) amina.getDocument(0)).remplirChamp("Nom", "Amina");
        ((Reglement) amina.getDocument(1)).approuver();
        ((PieceJustificative) amina.getDocument(2)).marquerFournie();

        // Ajout d'un document
        amina.ajouterDocument(new PieceJustificative(
                "PDF", false, "Demande de bourse"
        ));

        // Modification du modèle local
        ((Formulaire) licence.getDocument(0))
                .remplirChamp("Nom", "Modification locale");

        // Affichage
        System.out.println("DOSSIER AMINA :\n" + amina);
        System.out.println("DOSSIER YOUSSEF :\n" + youssef);
        System.out.println("DOSSIER KARIM :\n" + karim);

        // Vérification du registre
        System.out.println("MODELE DU REGISTRE :\n"
                + registre.retirerDossier("LICENCE", "Test"));
    }
}