package METADONNEES;

public class Image {
	private long taille ;
	private int hauteurImage ; 
	private int largeurImage ;
	private String marqueCamera ;
	// <Canon, Iphone , SONY>
	private String modeleCamera ;
	// <Canon EOS 80D , iPhone 14 Pro>
	private String latitude ;
	private String longitude ;
	
	public Image() {}

	// help one


	public Image(long taille, int hauteurImage,int largeurImage,String marqueCamera,String modeleCamera,String latitude, String longitude) {
		this.taille = taille;
		this.hauteurImage = hauteurImage ;
		this.largeurImage = largeurImage ; 
		this.marqueCamera = marqueCamera ;
		this.modeleCamera = modeleCamera ;
		this.latitude = latitude ;
		this.longitude = longitude;}
	
	public Image(int largeurImage,int hauteurImage ) {
		this.hauteurImage = hauteurImage ;
		this.largeurImage = largeurImage ;}
	
	public Image(int hauteurImage,int largeurImage,String marqueCamera,String modeleCamera){
		this.hauteurImage = hauteurImage ;
		this.largeurImage = largeurImage ; 
		this.marqueCamera = marqueCamera ;
		this.modeleCamera = modeleCamera ;}
	
	public void setTaille(long taille) {this.taille = taille;}
	
	public void setHauteurImage(int hauteurImage) {this.hauteurImage = hauteurImage;}

	public void setLargeurImage(int largeurImage) {this.largeurImage = largeurImage;}

	public void setMarqueCamera(String marqueCamera) {this.marqueCamera = marqueCamera;}

	public void setModeleCamera(String modeleCamera) {this.modeleCamera = modeleCamera;}

	public void setLatitude(String latitude) {this.latitude = latitude;}
	
	public void setLongitude(String longitude) {this.longitude = longitude;}

	public long getTaille() {return this.taille;}
	
	public int getHauteurImage() {return this.hauteurImage;}

	public int getLargeurImage() {return this.largeurImage;}

	public String getMarqueCamera() {return this.marqueCamera;}

	public String getModeleCamera() {return this.modeleCamera;}

	public String getCoordonneesGps() {return this.latitude + this.longitude;}

	public String toString() {return "\nTaille : \t"+ this.taille +
					"\nHauteur :\t" + this.hauteurImage +
					"\nLargeur :\t" + this.largeurImage +
					"\nMarque Camera :\t" + this.marqueCamera + 
					"\nModele Camera :\t" + this.modeleCamera + 
					"\nCoordonnées GPS :\t Latitude " + this.latitude + "\tLongitude :" + this.longitude + "\n";}
}