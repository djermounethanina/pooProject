package FILTRE;

import java.io.*;
import java.util.*;

public class VerificateurType {

	public static String detecterType(File fichier) throws IOException {
		if (fichier == null || !fichier.isFile() || fichier.length() < 8) {
			return null;
		}

		try (FileInputStream lecteur = new FileInputStream(fichier)) {
			byte[] octetsSignes = lecteur.readNBytes(8);
			if (octetsSignes.length < 8) {
				return null;
			}

			int[] octetsNonSignes = new int[8];
			for (int i = 0; i < 8; i++) {
				octetsNonSignes[i] = octetsSignes[i] & 0xFF;
			}

			int[] signatureJpg = new int[] { 0xFF, 0xD8, 0xFF };
			int[] signaturePng = new int[] { 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A };

			if (Arrays.equals(octetsNonSignes, 0, signatureJpg.length, signatureJpg, 0, signatureJpg.length)) {
				return "JPG";
			}
			if (Arrays.equals(octetsNonSignes, 0, signaturePng.length, signaturePng, 0, signaturePng.length)) {
				return "PNG";
			}
			return null;
		}
	}

	public static boolean verifierSignature(File fichier) throws IOException {
		return detecterType(fichier) != null;
	}

	public static boolean verifierExtension(File fichier) {
		String nomFichier = fichier.getName().toLowerCase();
		int indicePoint = nomFichier.lastIndexOf('.');
		if (indicePoint == -1) {
			return false;
		}

		String extension = nomFichier.substring(indicePoint + 1);
		return extension.equals("jpg") || extension.equals("jpeg") || extension.equals("png");
	}

	public static boolean correspondanceExtensionSignature(File fichier) throws IOException {
		String typeReel = detecterType(fichier);
		if (typeReel == null || !verifierExtension(fichier)) {
			return false;
		}

		String nomFichier = fichier.getName().toLowerCase();
		String extension = nomFichier.substring(nomFichier.lastIndexOf('.') + 1);

		if (typeReel.equals("PNG")) {
			return extension.equals("png");
		}
		if (typeReel.equals("JPG")) {
			return extension.equals("jpg") || extension.equals("jpeg");
		}
		return false;
	}
}