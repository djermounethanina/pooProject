package CLI;
import com.drew.imaging.ImageProcessingException;
import METADONNEES.* ;
import METADONNEES.Image;
import STEG.Steganographie;
import FILTRE.* ;
import java.io.* ;
import javax.imageio.* ;
import java.awt.image.BufferedImage;

public class Main {
	public static void main(String[] args) {
		int argslength = args.length ;

		// java type shit
		try {
			if (argslength == 0) {
				throw new IncorrectArgument("Pas d'arguments. -h ou --help pour afficher l'aide.\n");}
	        
			switch(args[0]){
	        	
				case "-h" : 
	        	case "--help" :
	        		System.out.println("Utilisation : java -jar cli.jar [OPTIONS]\n"
	        			        + "\n"
	        			        + "Options :\n"
	        			        + "  -h, --help \t \t Affiche l'aide.\n"
	        			        + "  -f or --file <fichier> \t \t   Analyse un fichier image (PNG ou JPEG).\n"
	        			        + "  -d or -dir or --directory <dossier>  \t \t  Analyse toutes les images d'un dossier et de ses sous-dossiers.\n"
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
	        		
	        	case "-f" :
					if (argslength <2) {throw new IncorrectArgument("Missing argument [1] : <fichier>") ;}

					File fichier = new File(args[1]) ;
	        		
					if (!fichier.exists()) {throw new FileNotFoundException("Le fichier n'existe pas : " + args[1] + ".");}
	        		
	        		if (!fichier.isFile()) {throw new IncorrectArgument(args[1] + "n'est pas un fichier.");}
	        		
	        		if (!MimeTypeChecker.checkSignature(fichier)) {throw new IOException(args[1] + "Type de fichier non supporté. Expected <png, jpg, jpeg>)");} // mettre la checkSignature en avant
	        		if(!MimeTypeChecker.checkExtension(fichier)){
	        			System.out.println("Extension de l'image" + args[1] + " est incorrect"); // si extension incorrecte mais image valide 
	        		}
	        		BufferedImage bufferedimage = MetadonneesExtractor.lireImage(fichier) ;
	        		Image image = MetadonneesExtractor.dimensionsImage(bufferedimage, fichier);
	        		MetadonneesExtractor.extraireMetadataExif(fichier, image);
	        		System.out.println(image);
	        		
	        		if(args.length > 2 ) {
	        			
	        			switch (args[2]){
	        			
	        			case "-s" : 
	        				
	        				if (argslength <4) {throw new IncorrectArgument("Missing argument [3] : <Texte a cacher>") ;}
	        				String texte = args[3] ; // texte a cacher
	        				if (texte.isEmpty()) {
	        				    throw new IncorrectArgument("Le texte a cacher est vide");} // verifier que texte n'est pas vide
	        				
	        				if (texte.chars().anyMatch(c -> c > 127)) {
	        			        throw new IncorrectArgument("Texte non ASCII Standard");} // verifier que texte respects the rules cad ASCII STANDARD ONLY 
	        			    
	        				BufferedImage pixels = MetadonneesExtractor.lireImage(fichier) ;  // image => Grille de pixels 
	        				if (!pixels.getColorModel().hasAlpha()) {
	        					throw new IncorrectArgument( " L'image " + args[1] + " n'as pas de composant ALPHA ") ;  // verification de l'existence de la composante alpha 
	        				  }
	        				
	        				BufferedImage NvPixels = Steganographie.cacherTexte(pixels, texte) ; // nouvelle image + message caché 
	        				File imageCree = new File("codedPictures/imageChiffré.png") ;
	        				Steganographie.creerImagePng(NvPixels, imageCree);
	        				 
	        			    break;
	        			 
	        			 case "-e" : 
	        				 if (args.length > 3) {
	        				        throw new IncorrectArgument("Cette option ne permet pas de dissimuler un message");
	        				  }
	        				 System.out.println("Le message caché : " + Steganographie.extraireTexte(bufferedimage));
	        				 
	        			     break ;
	        			 
	        			 default : 
	     	        		throw new IncorrectArgument("Option inconnue :" + args[2]); // option hors les 2
	     	        	     
	        		}
	        	}
	        		
	        		
	        		
	        		
	        		
	        		break;

				case "-d" :
					if (argslength <2) {throw new IncorrectArgument("Missing argument [1] : <file>") ;}
					File dossier = new File(args[1]);
					if (dossier == null || !dossier.exists() || !dossier.isDirectory()) {
				            throw new IncorrectArgument("Argument non valide.");
				    }
					Explorer.recExplorer(dossier);
	        		break ;
				
	        	    
	        	default : 
	        		throw new IncorrectArgument("Option inconnue :" + args[0]); // option hors les 3 ou utulisateur tape rien du tout 
	        	
	        	
		}}
		
		catch(ArrayIndexOutOfBoundsException e) {System.err.println("Erreur :"+ e.getMessage());e.printStackTrace(); }
		catch (IncorrectArgument e) {System.err.println("Erreur : " + e.getMessage());e.printStackTrace();} 
		catch (ImageProcessingException e) {System.err.println("Erreur : Probleme d'analyse des metadonnees de l'image "); e.printStackTrace();}
		catch (IOException e){System.err.println("Erreur : "+ e.getMessage());e.printStackTrace();} 


}}