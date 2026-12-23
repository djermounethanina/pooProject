package FILTRE;

import java.io.* ;
import java.util.*;

public class MimeTypeChecker {

	public static boolean checkExtension(File fichier){
		String nomFichier = fichier.getName().toLowerCase() ;
		int indicePoint = nomFichier.lastIndexOf('.') ;

		// indide i =? 0
		// if (indicePoint <= 0 ) { // indide i =? 0
		//	return false ;}

		if (indicePoint == -1 ) {
			return false ;}

		String fichierExtension = nomFichier.substring(indicePoint+1) ;
	
		if (fichierExtension.equals("jpg") ||fichierExtension.equals("jpeg") || fichierExtension.equals("png")) {
			 return true ;}

	    return false ;}
	
	public static boolean checkSignature(File fichier) throws IOException {
		if (fichier == null || !fichier.isFile()) {return false;}
		if (fichier.length() < 8) {return false;}

		try (FileInputStream reader = new FileInputStream(fichier)) { 
			byte[] octetsSignes = reader.readNBytes(8);

			if (octetsSignes.length < 8) {
	                return false;}
			
			int[] octetsNonSignes = new int[8];
			for (int i = 0; i < 8; i++) {
                octetsNonSignes[i] = octetsSignes[i] & 0xFF;}
			
			int[] jpgSignature = new int[]{0xFF, 0xD8};
			int[] pngSignature = new int[]{0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A};
			
			boolean isJpg = Arrays.equals(octetsNonSignes, 0, jpgSignature.length,
											jpgSignature, 0, jpgSignature.length);

			boolean isPng = Arrays.equals(octetsNonSignes, 0, pngSignature.length,
											pngSignature, 0, pngSignature.length);
	
			return isJpg || isPng ;}}
}