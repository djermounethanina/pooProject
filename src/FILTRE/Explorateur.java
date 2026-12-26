package FILTRE;

import METADONNEES.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;

import com.drew.imaging.ImageProcessingException;

public class Explorateur {

    public static void explorerRecursivementCLI(File dossier) {
        int nbImages = explorerDossierRecursivementCLI(dossier);
        if (nbImages == 0) {
            System.out.println("Aucune image valide (PNG ou JPEG) trouvée dans : " + dossier.getPath());
        }
    }

    public static int explorerDossierRecursivementCLI(File dossier) { // elle explore les fichiers et affiche leurs metadonnes one by one (by tableau )
        File[] elements = dossier.listFiles();
        if (elements == null) {
            System.err.println("Erreur");
            return -1;
        }
        int compteur = 0;

        for (File element : elements) {
            if (Files.isSymbolicLink(element.toPath())) {
                continue;
            }
            if (element.isDirectory()) {
                int sousCompteur = explorerDossierRecursivementCLI(element);
                if (sousCompteur > 0) {
                    compteur += sousCompteur;
                }
            } else if (element.isFile()) {
                try {
                    if (VerificateurType.verifierSignature(element)) {
                        if (!VerificateurType.correspondanceExtensionSignature(element)) {
                            System.err.println("Avertissement : l'extension de " + element.getName()
                                    + " ne correspond pas à son format réel.");
                        }

                        BufferedImage imageTampon = ExtracteurMetadonnees.lireImage(element);
                        ImageMeta image = ExtracteurMetadonnees.extraireDimensionsImage(imageTampon, element);
                        ExtracteurMetadonnees.extraireMetadonneesExif(element, image);

                        System.out.println(element);
                        System.out.println(image);
                        compteur++;
                    }
                } catch (IOException | ImageProcessingException e) {
                    System.err.println("Erreur sur " + element.getName() + " : " + e.getMessage());
                } catch (RuntimeException e) {
                    System.err.println("Erreur inattendue sur " + element.getName() + " : " + e);
                }
            }
        }

        return compteur;
    }

    public static ArrayList<File> explorerDossierRecursivementGUI(File dossier){ // elle explore un dossier recursivement et retourne une liste de fichiers 
        ArrayList<File> images = new ArrayList<>(); // creer la liste images 
        File[] fichiersDossier = dossier.listFiles(); // tableau fichiersDossiers contiens les chemins de tout les elements du dossier grace a listFiles

        if (fichiersDossier == null) {
        return images; // retourner une liste vide
        }
        for (File fichier : fichiersDossier ) { // boucle for each des elements du tableau fichiersDossier

        if (fichier.isDirectory()) {  //  si fichier est un dossier on lexplore encore et on rajoute ces fichier a notre liste principale 
        images.addAll(explorerDossierRecursivementGUI(fichier));

    } else if (fichier.isFile()) {
        try {
            if (VerificateurType.verifierSignature(fichier)) {
                images.add(fichier); // on ajoute a la liste si la signature match
            }
        } catch (IOException e) { // ou cas de problemes de lecture du fichier
            System.err.println("Erreur sur " + fichier.getName() + e.getMessage()); //
        }   
      }  
        

     }
     return images ;
  }


}