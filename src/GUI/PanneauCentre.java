package GUI;

import java.io.File;
import java.util.ArrayList;
import javax.swing.* ;
import java.awt.*;
import java.awt.event.*;


public class PanneauCentre extends Panneau {
    private JFrame fenetre ;
    private JButton boutonRepertoire ;
    private JButton boutonHistorique ;
    private ArrayList<File> chemins = new ArrayList<>(); // les chemins des fichiers dans le jpanel 
    private DefaultListModel<ImageIcon> fichiers; // creer la boite de donnees ou on aura les carrées (imageicon) des fichiers images a afficher dans la jpanel  
    private JList<ImageIcon> liste; //  la liste des carrées  (imageicon)
    private JScrollPane defilement; // le cadre de defilement pour la boite des carrees si y'en a bcp



    public PanneauCentre(JFrame f){
        super(); 
        this.fenetre = f;

        JPanel boutons = new JPanel() ;
        boutonRepertoire = new JButton("DOSSIER");
        boutonRepertoire.setBackground(Color.LIGHT_GRAY);
        boutonHistorique = new JButton("HISTORIQUE");
        boutonHistorique.setBackground(Color.LIGHT_GRAY);
        boutons.add(boutonRepertoire);
        boutons.add(boutonHistorique);

        fichiers = new DefaultListModel<>(); // initilaiser une boite a données vide
        liste = new JList<>(fichiers); // intilaiser le composant ( liste ) qui contient la liste des fichiers , pour que les fichiers ajoutés a la boite s'affiche sur l'ecran
        defilement = new JScrollPane(liste); // initilaiser le cadre de defilement
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // selectionner un element max a la fois  

        liste.setLayoutOrientation(JList.HORIZONTAL_WRAP); // mettre les elements de la liste de gauche a droite
        liste.setVisibleRowCount(-1); // -1 veut dire : ne fixe pas de nombre de lignes, mets autant de cases par ligne que la largeur le permet 
        liste.setFixedCellWidth(115); // largeur des images carres
        liste.setFixedCellHeight(100); // largeur des images carres

        
        add(boutons, BorderLayout.NORTH);
        add(defilement, BorderLayout.CENTER);
        

        listenerRepertoire();
        listenerHistorique();
        
    }

    private void listenerRepertoire() { // listener repertoire
        ActionListener ListenerRepertoire = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
               // historiqueActif = false;
               // actualiser();
            }
        };
    }

    private void listenerHistorique() {
        ActionListener ListenerHistorique = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
               // historiqueActif = true;
               // actualiser();
            }
        };
    }

     private void listenerSelection() {
        ActionListener ListenerSelection = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
               // pour le fichier selectionne 
               // 
            }
        };
    }

}
