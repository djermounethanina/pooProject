package GUI ;

import javax.swing.* ;
import java.awt.* ; 
import java.awt.event.*; // pour les classes anonymes des listeners 
import java.io.File;
import FILTRE.*;

public class FenetreGui {
	private JFrame fenetrePrincipale ;
	private int largeur; 
	private int hauteur;
	private PanneauBarreHaut barre ; 
	private PanneauAffichage affichage ;
	private PanneauCentre centre ;
	private File dossierActuel = new File(".") ;
	private boolean historiqueActif = false;

	public FenetreGui(int l , int h ) { // constructeur pour intialiser notre gui 
		fenetrePrincipale = new JFrame() ; 
		this.largeur = l ;
		this.hauteur = h ; 
	}
	
 public void initialiserFenetre() {
	fenetrePrincipale.setSize(largeur, hauteur); // set la taille de la fenetre 
	fenetrePrincipale.setTitle("GUI PROJET POO"); // le titre de la fenetre 
	
	// mettre les pannels
	barre = new PanneauBarreHaut(this) ; 
	affichage = new PanneauAffichage(fenetrePrincipale);
	centre = new PanneauCentre(this,affichage) ;
	// mettre le layouts
	fenetrePrincipale.add(barre,BorderLayout.NORTH );
	fenetrePrincipale.add(affichage,BorderLayout.EAST);
	fenetrePrincipale.add(centre,BorderLayout.CENTER);

	fenetrePrincipale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // arrête tout le programme apres que l'utilisateur clique sur exit, "JFrame.EXIT_ON_CLOSE" est une constante ou : c'est juste un nombre qui sert d'étiquette qui indique à la fenêtre quoi faire quand l'utilisateur clique sur la croix justement
	fenetrePrincipale.setVisible(true); // faire apparaitre la fenetre ( we usually put in the end because we need to finish all the configuration of the window before actually showing it )
	
}

// faut mettre les fonctions pour les fonctionnalitées de la gui ici , car tout les panneaux sont concernées et ils sont liés par ces fonctionnalitées 

 public void Parcourir(){
	JFileChooser dossier = new JFileChooser(dossierActuel); // on ouvre la fenetre de selection sur ce chemin
	dossier.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY); // on selecte que les dossiers 
	if (dossier.showOpenDialog(fenetrePrincipale) != JFileChooser.APPROVE_OPTION) { // showOpenDialog(fenetrePrincipale) : faire apparaitre la fenetre de selection
        return; // si JFileChooser.APPROVE_OPTION renvoie 0 c que l'utilisateur a annuler le choix
    }
        File choisi = dossier.getSelectedFile(); // avoir le chemin du dossier choisi  
        if (!choisi.isDirectory() || !choisi.canRead()) { // cas ou ce nest pas un dossier ou on a pas pu le lire 
             JOptionPane.showMessageDialog(fenetrePrincipale,"Dossier illisible : " + JOptionPane.ERROR_MESSAGE);
        }
		dossierActuel = choisi ; // on mets a jour le dossierActuel
		Refresh(); // mettre le chemin dans le jlabel et afficher les fichier
	}
 

 public void Refresh(){ 
	File dossier ;
	if (historiqueActif){  // choisis le chemin du dossier historique vu que true 
	  dossier = new File("ImageCodes"); // le chemin du dossieer historique qui est situé a la racine 
	  dossier.mkdirs();              // le crée seulement s'il n'existe pas ( cad vide)	

	}else{ // choisis le chemin du dossier actuel vu que false 
		dossier = dossierActuel ;// le dossier quon a parcouru
	  
	}
	barre.afficherChemin(dossier.getAbsolutePath()); // affiche le chemin dans jlabel 
    centre.AfficherGrilleCentre(Explorateur.explorerDossierRecursivementGUI(dossier)); // affiche le contenue du dossier choisit 
 }

 public void afficherDossier() { 
	historiqueActif = false;   
    Refresh();                  
}

 public void afficherHistorique() { 
	historiqueActif = true;
    Refresh();
}

}


