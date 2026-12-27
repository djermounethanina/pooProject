package STEG;

import CLI.*;
import javax.imageio.*;
import java.awt.image.*;
import java.io.*;

public class Steganographie {

	public static final String TAG = "TAG"; // notre tag

	public static BufferedImage cacherTexte(BufferedImage pixels, String texte) throws ArgumentIncorrect {
		int NbPixels = pixels.getWidth() * pixels.getHeight(); // nombre total des pixels de limage
		int max = NbPixels - TAG.length();// max de pixels ou mettre texte
		if (texte.length() > max) {
			throw new ArgumentIncorrect("Texte trop long "); // check if texte can fit in image or not
		}
		if (contientTag(pixels)) {
			throw new ArgumentIncorrect("L'image contient deja un message"); // verifier si limage contient deja un
																				// message cache
		}

		int flag;
		for (int i = 0; i < TAG.length(); i++) { // ecrire le tag dans les 3 premiers pixels
			if (i < TAG.length() - 1) {
				flag = 1; // pour T et A
			} else {
				flag = 0; // dernière lettre du tag
			}
			cacherCar(pixels, i, flag, TAG.charAt(i)); // charAT(i) renvoie le caractere a cette position la
		}
		int j = 0;
		while (j < texte.length()) { //
			if (j < texte.length() - 1) {
				flag = 1; // ya encore des lettres a ecrire
			} else {
				flag = 0; // derniere lettre a ecrire
			}
			cacherCar(pixels, TAG.length() + j, flag, texte.charAt(j));
			j++;
		}

		return pixels;
	}

	public static void cacherCar(BufferedImage image, int pixel, int flag, char car) {
		int colonne = pixel % image.getWidth();
		int ligne = pixel / image.getWidth();

		int carBinaire = (int) car; // car --> ASCII
		int octet = flag << 7 | carBinaire; // flag+car(ASCII)

		int paquetA = (octet >> 6) & 0b00000011; // paquetA = (30 bits = 0 ) + 2 premiers bits [7,6] de octet
		int paquetR = (octet >> 4) & 0b00000011; // paquetB = (30 bits = 0 ) + 2 premiers bits [5,4] de octet
		int paquetG = (octet >> 2) & 0b00000011; // paquetG = (30 bits = 0 ) + 2 premiers bits [3,2] de octet
		int paquetB = octet & 0b00000011; // paquetB = (30 bits = 0 ) + 2 premiers bits [1,0] de octet

		int ARGB = image.getRGB(colonne, ligne); // les 32 bits du pixel , A=8 bits R=8 bits G=8 bits B=8 bits
		int NvPixel = ARGB & 0xFCFCFCFC; // masque 11111100 pour chaque canal des 32 bits
		NvPixel = NvPixel | (paquetA << 24); // remplie les 2 bits [25,24]du canal A
		NvPixel = NvPixel | (paquetR << 16);
		NvPixel = NvPixel | (paquetG << 8);
		NvPixel = NvPixel | (paquetB);

		image.setRGB(colonne, ligne, NvPixel); // reecrire le nouveau pixel

	}

	

	public static StringBuilder extraireTexte(BufferedImage image) throws ArgumentIncorrect {
		if (!contientTag(image)) { // si ya pas TAG ya pas de message
			throw new ArgumentIncorrect("la photo ne contient pas de message caché ");
		}

		StringBuilder texte = new StringBuilder();
		int pixel = TAG.length();
		int car;
		int flag;

		do {
			car = lireCar(image, pixel); // l'octet de 8 bits lu dans le pixel
			flag = (car >> 7) & 0b00000001; // on extrait le flag (bit 7)
			char C = (char) (car & 0b01111111); // on extrait le les 7 bits du caractere grace au masque -> Char
			texte.append(C); // on rajoute le char a la fin de texte
			pixel++;
		} while (flag == 1);

		return texte;

	}

	public static int lireCar(BufferedImage image, int pixel) {
		int colonne = pixel % image.getWidth();
		int ligne = pixel / image.getWidth();

		int ARGB = image.getRGB(colonne, ligne); // avoir les 32 bits du pixel pour le lire

		int MaskedARGB = ARGB & 0x03030303; // pour avoir 0000 00(2bits A ) + 0000 00(2bits R)+ 0000 00(2bits G)+ 0000
											// 00(2bits B)

		int paquetA = (MaskedARGB >> 18) & 0b11000000; // on ramene les 2 bits de A [24-25] directement a [6-7] et au
														// meme temps on rajoute un masque pour avoir que ces deux bits
														// la
		int paquetR = (MaskedARGB >> 12) & 0b00110000; // meme chose pour R 16-17 → 4-5
		int paquetG = (MaskedARGB >> 6) & 0b00001100; // meme chose pour G 8-9 → 2-3
		int paquetB = MaskedARGB & 0b00000011; // meme chose pour B

		int car = paquetA | paquetR | paquetG | paquetB;
		return car;
	}

	public static boolean contientTag(BufferedImage image) {
		int[] tag = { 212, 193, 71 }; // les valeurs des 3 premiers pixels si T A G avec les flags 1,1,0 existent deja
		for (int i = 0; i < TAG.length(); i++) {
			if (lireCar(image, i) != tag[i]) { // si ya pas TAG ya pas de message
				return false;
			}
		}
		return true;
	}


    public static File creerImagePng(BufferedImage image, File nomFichier) throws IOException {
		String nom = nomFichier.getName(); // le nom du fichier
        int p = nom.lastIndexOf('.'); // index du "point" dans le nom du fichier
         if (p > 0) { // si le fichier nas pas de point ou il commence avc un skip
         nom = nom.substring(0, p ); // on garde que le nom du fichier sans extension
          }
        File dossierHistorique = new File("imageCodes"); // 
        dossierHistorique.mkdirs(); // créé s'il n'existe pas ( premiere photo)
        File imageCree = new File(dossierHistorique, nom + "Code.png"); // cree la nouvelle image codé (son nom et son chemin) 
		boolean creation = ImageIO.write(image, "png", imageCree); //  creer le fichier
		if (!creation) {
			throw new IOException("creation de l'image impossible ");
		}
		System.out.println("Image crée avec succes ");
		return imageCree ;
	}

}	
