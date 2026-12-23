package CLI;

import com.drew.imaging.ImageProcessingException;
import METADONNEES.*;
import STEG.Steganographie;
import FILTRE.*;
import java.io.*;
import java.awt.image.BufferedImage;

public class Main {
	public static void main(String[] args) {
		int nbArguments = args.length;
		try {
			if (nbArguments == 0) {
				throw new ArgumentIncorrect("Pas d'arguments. -h ou --help pour afficher l'aide.\n");
			}
			switch (args[0]) {
				case "-h":
				case "--help":
					if (nbArguments > 1) {
						throw new ArgumentIncorrect("pas d'arguments avec le -h");
					}
					System.out.println("Utilisation : java -jar cli.jar [OPTIONS]\n"
							+ "\n"
							+ "Options :\n"
							+ "  -h, --help \t \t Affiche l'aide.\n"
							+ "  -f ou --file \t \t   Analyse un fichier image (PNG ou JPEG).\n"
							+ "  -d ou --dossier  \t \t  Analyse toutes les images d'un dossier et de ses sous-dossiers.\n"
							+ "  -s \"<texte>\" \t \t   Avec -f : cache le texte dans l'image.\n"
							+ "  \t \t \t \t   Autorisés : a-z, A-Z, 0-9, espace et ponctuation ASCII.\n"
							+ "  \t \t \t \t   Interdits : accents (é, à, ç...), €, emojis.\n"
							+ "  -e \t \t             Avec -f : extrait le texte caché de l'image.\n"
							+ "\n"
							+ "Remarque : -f et -d ne peuvent pas être utilisés ensemble.\n"
							+ "\n"
							+ "Exemples :\n"
							+ "  java -jar cli.jar -f photo.jpeg\n"
							+ "  java -jar cli.jar -d .\n"
							+ "  java -jar cli.jar -f image.png -s \"mon texte\"\n"
							+ "  java -jar cli.jar -f image.png -e");
					break;

				case "-f":
				case "--file":
					if (nbArguments < 2) {
						throw new ArgumentIncorrect("Argument manquant [1] : <fichier>");
					}

					File fichier = new File(args[1]);
					if (!fichier.exists()) {
						throw new FileNotFoundException("Le fichier n'existe pas : " + args[1] + ".");
					}

					if (!fichier.isFile()) {
						throw new ArgumentIncorrect(args[1] + " n'est pas un fichier.");
					}

					if (!VerificateurType.verifierSignature(fichier)) {
						throw new IOException(args[1] + " : Type de fichier non supporté. Attendu : <png, jpg, jpeg>");
					}
					if (!VerificateurType.correspondanceExtensionSignature(fichier)) {
						System.err.println("Extension de l'image " + args[1] + " est incorrecte");
					}

					BufferedImage imageTampon = ExtracteurMetadonnees.lireImage(fichier);
					Image image = ExtracteurMetadonnees.extraireDimensionsImage(imageTampon, fichier);
					ExtracteurMetadonnees.extraireMetadonneesExif(fichier, image);
					System.out.println(image);

					if (args.length > 2) {

						switch (args[2]) {

							case "-d":
							case "--dossier":
							case "--directory":
								throw new ArgumentIncorrect(
										"Les options -f et -d ne peuvent pas être utilisées ensemble.");

							case "-s":

								if (nbArguments < 4) {
									throw new ArgumentIncorrect("Argument manquant [3] : <Texte à cacher>");
								}
								if (nbArguments > 4) {
									throw new ArgumentIncorrect("Trop d'arguments fournis");
								}

								String texte = args[3];
								if (texte.isEmpty()) {
									throw new ArgumentIncorrect("Le texte à cacher est vide");
								}

								if (texte.chars().anyMatch(c -> c > 127)) {
									throw new ArgumentIncorrect("Texte non ASCII standard");
								}

								BufferedImage pixels = ExtracteurMetadonnees.lireImage(fichier);

								if (!pixels.getColorModel().hasAlpha()) {
									throw new ArgumentIncorrect(
											"L'image " + args[1] + " n'a pas de composant ALPHA");
								}

								BufferedImage nouveauxPixels = Steganographie.cacherTexte(pixels, texte);

								File imageCreee = new File("codedPictures/imageChiffré.png");
								Steganographie.creerImagePng(nouveauxPixels, imageCreee);

								break;

							case "-e":
								if (args.length > 3) {
									throw new ArgumentIncorrect("Cette option ne permet pas de dissimuler un message");
								}
								System.out.println("Le message caché : " + Steganographie.extraireTexte(imageTampon));

								break;

							default:
								throw new ArgumentIncorrect("Option inconnue : " + args[2]);
						}
					}

					break;

				case "-d":
				case "--dossier":
				case "--directory":
					if (nbArguments < 2) {
						throw new ArgumentIncorrect("Argument manquant [1] : <dossier>");
					}
					if (nbArguments > 2) {
						if (args[2].equals("-f") || args[2].equals("--fichier") || args[2].equals("--file")) {
							throw new ArgumentIncorrect("Les options -f et -d ne peuvent pas être utilisées ensemble.");
						}
						throw new ArgumentIncorrect("Trop d'arguments fournis");
					}

					File dossier = new File(args[1]);
					if (!dossier.exists() || !dossier.isDirectory()) {
						throw new ArgumentIncorrect("Argument non valide.");
					}
					Explorateur.explorerRecursivement(dossier);
					break;

				default:
					throw new ArgumentIncorrect("Option inconnue : " + args[0]);

			}
		}

		catch (ArgumentIncorrect e) {
			System.err.println("Erreur : " + e.getMessage());
			System.exit(1);
		} catch (ImageProcessingException e) {
			System.err.println("Erreur : Problème d'analyse des métadonnées de l'image : " + e.getMessage());
			System.exit(1);
		} catch (IOException e) {
			System.err.println("Erreur : " + e.getMessage());
			System.exit(1);
		} catch (RuntimeException e) {
			String detail = (e.getMessage() != null) ? e.getMessage() : e.getClass().getSimpleName();
			System.err.println("Erreur inattendue : " + detail);
			System.exit(1);
		}

	}
}