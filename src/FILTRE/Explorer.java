package FILTRE;

import METADONNEES.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import com.drew.imaging.ImageProcessingException;

public class Explorer {

    public static void recExplorer(File dossier) {
        int nbImages = recExplorerHelper(dossier);
        if (nbImages == 0) {
            System.out.println("Aucune image valide (PNG ou JPEG) trouvée dans : " + dossier.getPath());
        }
    }

    private static int recExplorerHelper(File dossier) {
        // makes un tableau de File , is filled with dossier contenants
        File[] elements = dossier.listFiles();

        // if the selected dossier sends nothing (and not 0) >>
        if (elements == null) {
            System.err.println("Erreur");
            return -1;
        }

        int compteur = 0;

        for (File element : elements) {
            // verifie si le fichier est un symbolic link
            // if yes, skips the whole section to avoid infinite loops
            if (Files.isSymbolicLink(element.toPath())) {
                continue;
            }
            // Premier appel - Comptage dans le dossier courant :
            // Chaque fois que la boucle trouve une image PNG ou JPEG valide directement
            // dans le dossier courant,
            // Elle ajoute 1 au compteur propre à ce dossier.

            // Dès que la boucle rencontre un sous-dossier, elle met en pause l'analyse du
            // dossier courant,
            // Explore le sous-dossier via un appel récursif et attend qu'il termine
            // pour récupérer son sous-total (sousCompteur).

            // Cumul des sous-totaux (if (sousCompteur > 0)) :
            // Une fois le sous-dossier terminé, son total est ajouté au compteur du dossier
            // parent.

            // La condition > 0 évite qu'un sous-dossier illisible (qui renvoie -1) ne
            // soustraie
            // Accidentellement 1 au total du dossier parent.

            // Vérification finale (recExplorer) :
            // Une fois l'exploration du dossier principal terminée, recExplorer récupère le
            // total global dans nbImages.
            // Si nbImages == 0, un message indique à l'utilisateur qu'aucune image valide
            // n'a été trouvée.
            if (element.isDirectory()) {
                int sousCompteur = recExplorerHelper(element);
                if (sousCompteur > 0) {
                    compteur += sousCompteur;
                }
            } else if (element.isFile()) {
                try {
                    if (verifierType.checkSignature(element)) {
                        if (!verifierType.extensionMatchesSignature(element)) {
                            System.err.println("Avertissement : l'extension de " + element.getName()
                                    + " ne correspond pas à son format réel.");
                        }

                        BufferedImage bufferedImage = MetadonneesExtractor.lireImage(element);
                        Image image = MetadonneesExtractor.dimensionsImage(bufferedImage, element);
                        MetadonneesExtractor.extraireMetadataExif(element, image);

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