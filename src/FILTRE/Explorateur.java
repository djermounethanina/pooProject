package FILTRE;

import METADONNEES.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import com.drew.imaging.ImageProcessingException;

public class Explorateur {
    public static void explorerRecursivement(File dossier) {
        int nbImages = explorerDossierRecursivement(dossier);
        if (nbImages == 0) {
            System.out.println("Aucune image valide (PNG ou JPEG) trouvée dans : " + dossier.getPath());
        }
    }

    private static int explorerDossierRecursivement(File dossier) {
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
                int sousCompteur = explorerDossierRecursivement(element);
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
                        Image image = ExtracteurMetadonnees.extraireDimensionsImage(imageTampon, element);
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
}