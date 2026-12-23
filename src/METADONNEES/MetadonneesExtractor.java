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

public class MetadonneesExtractor {

	public static BufferedImage lireImage(File fichier) throws IOException {
		BufferedImage bufferedimage = ImageIO.read(fichier);
		if (bufferedimage == null) {
			throw new IOException("Unreadable file : " + fichier.getName());
		}
		return bufferedimage;
	}

	public static Image dimensionsImage(BufferedImage bufferedimage, File fichier) {
		int largeur = bufferedimage.getWidth();
		int hauteur = bufferedimage.getHeight();

		Image image = new Image(largeur, hauteur);
		image.setTaille(fichier.length());

		return image;
	}

	public static void extraireMetadataExif(File fichier, Image image) throws IOException, ImageProcessingException {
		Metadata metadonneesFichier = ImageMetadataReader.readMetadata(fichier);
		ExifIFD0Directory exifDir = metadonneesFichier.getFirstDirectoryOfType(ExifIFD0Directory.class);

		String marque = null;
		String modele = null;

		if (exifDir != null) {
			marque = exifDir.getString(ExifIFD0Directory.TAG_MAKE);
			modele = exifDir.getString(ExifIFD0Directory.TAG_MODEL);
		}

		image.setMarqueCamera((marque != null && !marque.isBlank()) ? marque.trim() : "inconnu");
		image.setModeleCamera((modele != null && !modele.isBlank()) ? modele.trim() : "inconnu");

		GpsDirectory gpsDir = metadonneesFichier.getFirstDirectoryOfType(GpsDirectory.class);
		GeoLocation loc = (gpsDir != null) ? gpsDir.getGeoLocation() : null;

		if (loc != null && !loc.isZero()) {
			double rawLatitude = loc.getLatitude();
			String latitudeDirection = (rawLatitude >= 0) ? "N" : "S";
			String latitude = String.format(Locale.US, "%.6f° %s", Math.abs(rawLatitude), latitudeDirection);

			double rawLongitude = loc.getLongitude();
			String longitudeDirection = (rawLongitude >= 0) ? "E" : "O";
			String longitude = String.format(Locale.US, "%.6f° %s", Math.abs(rawLongitude), longitudeDirection);

			image.setLatitude(latitude);
			image.setLongitude(longitude);
		} else {
			image.setLatitude("inconnu");
			image.setLongitude("inconnu");
		}
	}
}