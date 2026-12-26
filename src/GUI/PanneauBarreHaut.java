package GUI;

import javax.imageio.ImageIO;
import javax.swing.* ;
import java.awt.* ; 
import java.awt.event.* ;
import java.io.*;
import javax.imageio.*;

public class PanneauBarreHaut extends Panneau {
	private JButton boutonParcourir ; 
	private JLabel cheminRepertoire ;
	private JButton boutonRefresh ; 
	private FenetreGui fenetre;


	public PanneauBarreHaut(FenetreGui f){
		super(); 
		this.fenetre = f ;
		cheminRepertoire = new JLabel ("Aucun repertoire pour le moment", SwingConstants.CENTER); // creer le label au millieu 
		boutonParcourir = new JButton("PARCOURIR"); // creer le button parcourir 
		boutonParcourir.setToolTipText("Parcourir");
		boutonParcourir.setBackground(Color.LIGHT_GRAY); // couleur du button = gris 
	 try {
   	 	Image grande = ImageIO.read(new File ("icons/refresh.png")); // lire l'image de type Image ( des pixels )
    	Image petite = grande.getScaledInstance(40, -1, Image.SCALE_SMOOTH);// retricir et eclaircir la photo avec getScaledInstance() ici on mets que la largeur=40 la hauteur c java de voir avc le bouton

		ImageIcon icon = new ImageIcon(petite) ;// turn it to type ImageIcon qui est une image emballé pour l'afficher sur des composants Swing
    	boutonRefresh = new JButton(icon); // creer le button refresh 
		boutonRefresh.setToolTipText("Refresh"); // le texte Recommencer s'affiche quand la souris passe au dessus du bouton 
		boutonRefresh.setBackground(Color.WHITE); // couleur du bouton 

	 } catch (IOException e) {
    	System.err.println("Image illisible : " + e.getMessage()); // probleme de lecture = exception 	
	 }

	 add(boutonParcourir, BorderLayout.WEST); // rajouter les composant au panel 
	 add(cheminRepertoire, BorderLayout.CENTER);
	 add(boutonRefresh, BorderLayout.EAST) ;


	 ListenerParcourir(); // brancher les deux listeners des boutons ( l'appel suffit c automatique )
	 ListenerRefresh();
	}

	public void ListenerParcourir(){
		ActionListener ListenerParcourir = new ActionListener(){ // declarer le listener du bouton parcourir
			@Override 
			public void actionPerformed(ActionEvent event){  // reecrire actionPeformed qui designe la reponse ou les instruction a faire lorsque le button associé a ce listener est cliqué
				fenetre.Parcourir(); 
			}
		};
		boutonParcourir.addActionListener(ListenerParcourir); // brancher le bouton au listener
	}
	
	public void ListenerRefresh(){
		ActionListener ListenerRefresh = new ActionListener(){ // meme chose qu'avant
			@Override 
			public void actionPerformed(ActionEvent event){
				fenetre.Refresh() ;
			}
		};
		boutonRefresh.addActionListener(ListenerRefresh);// brancher le bouton au listener
	}

	public void afficherChemin(String texte) {
        cheminRepertoire.setText(texte);  // pour afficher le chemin dossier actuel 
     }


}
