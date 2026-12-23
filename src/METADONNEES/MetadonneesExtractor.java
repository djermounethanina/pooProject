package METADONNEES;

import java.io.* ;
import com.drew.imaging.ImageProcessingException;

import javax.imageio.ImageIO ;
import java.awt.image.BufferedImage;
// data-extractor 
import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.*; // repertoires de toute les metadonnes exif
import com.drew.lang.GeoLocation;
import java.util.Locale;

public class MetadonneesExtractor {
	// code code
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

		Image image = new Image(largeur,hauteur);
		image.setTaille(fichier.length());

		return image ;
	}
	

	public static void extraireMetadataExif (File fichier, Image image) throws IOException,ImageProcessingException {

		Metadata metadonneesFichier = ImageMetadataReader.readMetadata(fichier); // lance la imageProcessingException 

		ExifIFD0Directory exifDir = metadonneesFichier.getFirstDirectoryOfType(ExifIFD0Directory.class);

		if (exifDir != null) {
		String marque = exifDir.getString(ExifIFD0Directory.TAG_MAKE);
        String modele = exifDir.getString(ExifIFD0Directory.TAG_MODEL);

		if (marque != null) {image.setMarqueCamera(marque);}
		if (modele != null) {image.setModeleCamera(modele);}
		}
		
		GpsDirectory gpsDir = metadonneesFichier.getFirstDirectoryOfType(GpsDirectory.class);
		if (gpsDir != null) {
	        GeoLocation loc = gpsDir.getGeoLocation();
	        if (loc != null && !loc.isZero()) {
			double rawLatitude = loc.getLatitude();
			double absLatitude = Math.abs(rawLatitude);

			String latitudeDirection;
			if (rawLatitude >= 0) {latitudeDirection = "N";}
			else {latitudeDirection = "S";}
		
			String latitude = String.format(Locale.US, "%.6f° %s", absLatitude, latitudeDirection);

			double rawLongitude = loc.getLongitude();
			double absLongitude = Math.abs(rawLongitude);

			String longitudeDirection;
			if (rawLongitude >= 0) {longitudeDirection = "E";}
			else {longitudeDirection = "O";}

			String longitude = String.format(Locale.US, "%.6f° %s", absLongitude, longitudeDirection);

	        image.setLatitude(latitude);
			image.setLongitude(longitude);}
		}
	}
}