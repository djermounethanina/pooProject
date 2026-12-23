package FILTRE;

import METADONNEES.*;
import java.awt.image.BufferedImage;
import java.io.*;
import com.drew.imaging.ImageProcessingException;

public class Explorer {
    public static void recExplorer(File dossier) {
        File[] elements = dossier.listFiles();
        if (elements == null) {
            System.err.println("Erreur : impossible d'accéder au dossier \"" + dossier.getPath()
                    + "\" (inexistant ou permissions insuffisantes).");
            return;
        }

        for (File element : elements) {
            if (element.isDirectory()) {
                recExplorer(element);
            } else if (element.isFile()) {
                try {
                    if (verifierType.checkSignature(element)) {
                        BufferedImage bufferedImage = MetadonneesExtractor.lireImage(element);
                        Image image = MetadonneesExtractor.dimensionsImage(bufferedImage, element);
                        MetadonneesExtractor.extraireMetadataExif(element, image);

                        System.out.println(element);
                        System.out.println(image);
                    }
                } catch (IOException | ImageProcessingException e) {
                    System.err.println("Erreur sur " + element.getName() + " : " + e.getMessage());
                } catch (RuntimeException e) {
                    String detail = (e.getMessage() != null) ? e.getMessage() : e.getClass().getSimpleName();
                    System.err.println("Erreur inattendue sur " + element.getName() + " : " + detail);
                }
            }
        }
    }
}