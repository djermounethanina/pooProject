package FILTRE;

import METADONNEES.*;
import java.awt.image.BufferedImage;
import java.io.* ;
import com.drew.imaging.ImageProcessingException;


public class Explorer{
    public static void recExplorer (File dossier) {
      
        File[] elements = dossier.listFiles();
        if (elements == null) {
            // add dossier vide exception?
            return;
        }

        for (File element : elements) {
            if (element.isDirectory()) {recExplorer(element);}
            else if (element.isFile()) {
                try {
                if (MimeTypeChecker.checkSignature(element)) {
                        BufferedImage bufferedImage = MetadonneesExtractor.lireImage(element);
                        Image image = MetadonneesExtractor.dimensionsImage(bufferedImage, element);
                        MetadonneesExtractor.extraireMetadataExif(element, image);

                        System.out.println(element);
                        System.out.println(image);
                 }
            } catch (IOException | ImageProcessingException e) {
                System.out.println("Erreur sur " + element.getName() + " : " + e.getMessage());}
            }
        }
    }
}