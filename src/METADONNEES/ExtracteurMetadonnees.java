package METADONNEES;

import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.Locale;

import com.drew.imaging.ImageProcessingException;
import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.*;
import com.drew.lang.GeoLocation;

public class ExtracteurMetadonnees {

	public static BufferedImage lireImage(File fichier) throws IOException {
		BufferedImage imageTampon = ImageIO.read(fichier);
		if (imageTampon == null) {
			throw new IOException("Fichier illisible : " + fichier.getName());
		}
		return imageTampon;
	}

	public static ImageMeta extraireDimensionsImage(BufferedImage imageTampon, File fichier) {
		int largeur = imageTampon.getWidth();
		int hauteur = imageTampon.getHeight();

		ImageMeta image = new ImageMeta(largeur, hauteur);
		image.setTaille(fichier.length());

		return image;
	}

	public static void extraireMetadonneesExif(File fichier, ImageMeta image) throws IOException, ImageProcessingException {
		Metadata metadonneesFichier = ImageMetadataReader.readMetadata(fichier);
		ExifIFD0Directory repertoireExif = metadonneesFichier.getFirstDirectoryOfType(ExifIFD0Directory.class);

		String marque = null;
		String modele = null;

		if (repertoireExif != null) {
			marque = repertoireExif.getString(ExifIFD0Directory.TAG_MAKE);
			modele = repertoireExif.getString(ExifIFD0Directory.TAG_MODEL);
		}

		image.setMarqueCamera((marque != null && !marque.isBlank()) ? marque.trim() : "inconnu");
		image.setModeleCamera((modele != null && !modele.isBlank()) ? modele.trim() : "inconnu");

		GpsDirectory repertoireGps = metadonneesFichier.getFirstDirectoryOfType(GpsDirectory.class);
		GeoLocation positionGps = (repertoireGps != null) ? repertoireGps.getGeoLocation() : null;

		if (positionGps != null && !positionGps.isZero()) {
			double latitudeBrute = positionGps.getLatitude();
			String directionLatitude = (latitudeBrute >= 0) ? "N" : "S";
			String latitude = String.format(Locale.US, "%.6f° %s", Math.abs(latitudeBrute), directionLatitude);

			double longitudeBrute = positionGps.getLongitude();
			String directionLongitude = (longitudeBrute >= 0) ? "E" : "O";
			String longitude = String.format(Locale.US, "%.6f° %s", Math.abs(longitudeBrute), directionLongitude);

			image.setLatitude(latitude);
			image.setLongitude(longitude);
		} else {
			image.setLatitude("inconnu");
			image.setLongitude("inconnu");
		}
	}
}