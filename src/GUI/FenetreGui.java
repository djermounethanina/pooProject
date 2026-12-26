package GUI ;

import javax.swing.* ;
import java.awt.* ; 
import java.awt.event.*; // pour les classes anonymes des listeners 

public class FenetreGui {
	private JFrame fenetrePrincipale ;
	private int largeur; 
	private int hauteur;

	public FenetreGui(int l , int h ) { // constructeur pour intialiser notre gui 
		fenetrePrincipale = new JFrame() ; 
		this.largeur = l ;
		this.hauteur = h ; 
	}
	
 public void initialiserFenetre() {
	fenetrePrincipale.setSize(largeur, hauteur); // set la taille de la fenetre 
	fenetrePrincipale.setTitle("GUI PROJET POO"); // le titre de la fenetre 
	
	// mettre les pannels
	PanneauBarreHaut barre = new PanneauBarreHaut(fenetrePrincipale) ;
	PanneauAffichage affichage = new PanneauAffichage(fenetrePrincipale);
	PanneauCentre centre = new PanneauCentre(fenetrePrincipale) ;
	// mettre le layout
	fenetrePrincipale.add(barre,BorderLayout.NORTH );
	fenetrePrincipale.add(affichage,BorderLayout.EAST);
	fenetrePrincipale.add(centre,BorderLayout.CENTER);

	fenetrePrincipale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // arrête tout le programme apres que l'utilisateur clique sur exit, "JFrame.EXIT_ON_CLOSE" est une constante ou : c'est juste un nombre qui sert d'étiquette qui indique à la fenêtre quoi faire quand l'utilisateur clique sur la croix justement
	fenetrePrincipale.setVisible(true); // faire apparaitre la fenetre ( we usually put in the end because we need to finish all the configuration of the window before actually showing it )
	
}

// faut mettre les fonctions pour les fonctionnalitées de la gui ici , car tout les panneaux sont concernées et ils sont liés par ces fonctionnalitées 
	
}