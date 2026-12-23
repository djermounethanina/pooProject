package FILTRE;

import java.io.*;
import java.util.*;

public class verifierType {

	public static String detecterType(File fichier) throws IOException {
		if (fichier == null || !fichier.isFile() || fichier.length() < 8) {
			return null;
		}

		try (FileInputStream reader = new FileInputStream(fichier)) {
			byte[] octetsSignes = reader.readNBytes(8);
			if (octetsSignes.length < 8) {
				return null;
			}

			int[] octetsNonSignes = new int[8];
			for (int i = 0; i < 8; i++) {
				octetsNonSignes[i] = octetsSignes[i] & 0xFF;
			}

			int[] jpgSignature = new int[] { 0xFF, 0xD8, 0xFF };
			int[] pngSignature = new int[] { 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A };

			if (Arrays.equals(octetsNonSignes, 0, jpgSignature.length, jpgSignature, 0, jpgSignature.length)) {
				return "JPG";
			}
			if (Arrays.equals(octetsNonSignes, 0, pngSignature.length, pngSignature, 0, pngSignature.length)) {
				return "PNG";
			}
			return null;
		}
	}

	public static boolean checkSignature(File fichier) throws IOException {
		// 1 if PNG ot JPG
		// 0 if null
		return detecterType(fichier) != null;
	}

	public static boolean checkExtension(File fichier) {
		String nomFichier = fichier.getName().toLowerCase();
		int indicePoint = nomFichier.lastIndexOf('.');
		// filename starts with "." or has no "."
		if (indicePoint == -1) {
			return false;
		}

		String extension = nomFichier.substring(indicePoint + 1);
		return extension.equals("jpg") || extension.equals("jpeg") || extension.equals("png");
	}


	// Vérifie que l'extension du nom de fichier correspond bien au format réel
	// De l'image détecté via ses octets magiques.
	
	// Détecte le type réel via detecterType(fichier) ("PNG" ou "JPG" ou null)
	// Et vérifie que l'extension est autorisée via checkExtension(fichier).

	// Extrait l'extension en minuscules après le dernier point '.'.
	// Compare le format réel avec l'extension :
	// - "PNG" -> doit se terminer par "png"
	// - "JPG" -> doit se terminer par "jpg" ou "jpeg"
	// Retourne false en cas de incohérence (ex. un vrai PNG renommé en .jpg).
	
	public static boolean matchExtensionSignature(File fichier) throws IOException {
		String typeReel = detecterType(fichier);
		if (typeReel == null || !checkExtension(fichier)) {
			return false;
		}

		String nomFichier = fichier.getName().toLowerCase();
		String ext = nomFichier.substring(nomFichier.lastIndexOf('.') + 1);

		if (typeReel.equals("PNG")) {
			return ext.equals("png");
		}
		if (typeReel.equals("JPG")) {
			return ext.equals("jpg") || ext.equals("jpeg");
		}
		return false;
	}
}