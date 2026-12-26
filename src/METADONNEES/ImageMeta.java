package METADONNEES;

public class ImageMeta {
	private long taille;
	private int hauteurImage;
	private int largeurImage;
	private String marqueCamera = "inconnu";
	private String modeleCamera = "inconnu";
	private String latitude = "inconnu";
	private String longitude = "inconnu";

	public ImageMeta() {
	}

	public ImageMeta(long taille, int largeurImage, int hauteurImage, String marqueCamera, String modeleCamera,
			String latitude, String longitude) {
		this.taille = taille;
		this.largeurImage = largeurImage;
		this.hauteurImage = hauteurImage;
		this.marqueCamera = marqueCamera;
		this.modeleCamera = modeleCamera;
		this.latitude = latitude;
		this.longitude = longitude;
	}

	public ImageMeta(int largeurImage, int hauteurImage) {
		this.largeurImage = largeurImage;
		this.hauteurImage = hauteurImage;
	}

	public ImageMeta(int largeurImage, int hauteurImage, String marqueCamera, String modeleCamera) {
		this.largeurImage = largeurImage;
		this.hauteurImage = hauteurImage;
		this.marqueCamera = marqueCamera;
		this.modeleCamera = modeleCamera;
	}

	public void setTaille(long taille) {
		this.taille = taille;
	}

	public void setHauteurImage(int hauteurImage) {
		this.hauteurImage = hauteurImage;
	}

	public void setLargeurImage(int largeurImage) {
		this.largeurImage = largeurImage;
	}

	public void setMarqueCamera(String marqueCamera) {
		this.marqueCamera = marqueCamera;
	}

	public void setModeleCamera(String modeleCamera) {
		this.modeleCamera = modeleCamera;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public long getTaille() {
		return this.taille;
	}

	public int getHauteurImage() {
		return this.hauteurImage;
	}

	public int getLargeurImage() {
		return this.largeurImage;
	}

	public String getMarqueCamera() {
		return this.marqueCamera;
	}

	public String getModeleCamera() {
		return this.modeleCamera;
	}

	public String getCoordonneesGps() {
		if (this.latitude == null || this.longitude == null
				|| this.latitude.equals("inconnu") || this.longitude.equals("inconnu")) {
			return "inconnu";
		}
		return this.latitude + ", " + this.longitude;
	}

	public String toString() {
		return "\nTaille : " + this.taille + " octets" +
				"\nHauteur : " + this.hauteurImage + " pixels" +
				"\nLargeur : " + this.largeurImage + " pixels" +
				"\nMarque Camera : " + this.marqueCamera +
				"\nModele Camera : " + this.modeleCamera +
				"\nCoordonnées GPS :  Latitude " + this.latitude + " Longitude :" + this.longitude + "\n";
	}
}