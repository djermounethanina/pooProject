package GUI;

import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.* ;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;


public class PanneauCentre extends Panneau {
    private FenetreGui fenetre ;
    private PanneauAffichage affichage;
    private JButton boutonRepertoire ;
    private JButton boutonHistorique ;
    private ArrayList<File> chemins = new ArrayList<>(); // les chemins des fichiers dans le jpanel 
    private DefaultListModel<ImageIcon> fichiers; // creer la boite de donnees ou on aura les carrées (imageicon) des fichiers images a afficher dans la jpanel  
    private JList<ImageIcon> liste; //  la liste des carrées  (imageicon)



    public PanneauCentre(FenetreGui f,  PanneauAffichage affichage){
        super(); 
        this.fenetre = f;
        this.affichage = affichage ;

        JPanel boutons = new JPanel() ;
        boutonRepertoire = new JButton("REPERTOIRE");
        boutonRepertoire.setBackground(Color.LIGHT_GRAY);
        boutonHistorique = new JButton("HISTORIQUE");
        boutonHistorique.setBackground(Color.LIGHT_GRAY);
        boutons.add(boutonRepertoire);
        boutons.add(boutonHistorique);

        fichiers = new DefaultListModel<>(); // initilaiser une boite a données vide
        liste = new JList<>(fichiers); // intilaiser le composant ( liste ) qui contient la liste des fichiers , pour que les fichiers ajoutés a la boite s'affiche sur l'ecran
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // selectionner un element max a la fois  

        liste.setLayoutOrientation(JList.HORIZONTAL_WRAP); // mettre les elements de la liste de gauche a droite
        liste.setVisibleRowCount(-1); // -1 veut dire : ne fixe pas de nombre de lignes, mets autant de cases par ligne que la largeur le permet 
        liste.setFixedCellWidth(100); // largeur des cases des images carres
        liste.setFixedCellHeight(100); // largeur des cases des images carres

        
        add(boutons, BorderLayout.NORTH);
        add(new JScrollPane(liste), BorderLayout.CENTER); // on rajoute un cadre de defilement pour la boite des carrees si y'en a bcp
        

        listenerRepertoire();
        listenerHistorique();
        listenerSelection() ;
        
    }

    public void listenerRepertoire() { // listener repertoire
        ActionListener ListenerRepertoire = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
               fenetre.afficherDossier();
            }
        };
        boutonRepertoire.addActionListener(ListenerRepertoire);// brancher le bouton au listener
    }

    public void listenerHistorique() {
        ActionListener ListenerHistorique = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
               fenetre.afficherHistorique() ;
            }
        };
        boutonHistorique.addActionListener(ListenerHistorique);// brancher le bouton au listener
    }

    public void listenerSelection() { // la reponse est laffichage dun contenue dans panneau affichage 
         ListSelectionListener ListenerSelection = new  ListSelectionListener() {
            @Override
            public void valueChanged( ListSelectionEvent event) {
               if(!event.getValueIsAdjusting()){ // si le choix de selection est fait 
                 int indice = liste.getSelectedIndex();
                 if (indice >= 0) { // -1 si rien n'est sélectionné
                     File fichierSelectionne = chemins.get(indice);
                     if (fichierSelectionne.isFile()) {
                         affichage.afficherPhoto(fichierSelectionne); // affichage photo
                         affichage.afficherInformations(fichierSelectionne); // affichage informations
                        }              
                    }
                }
            }
        };    
      liste.addListSelectionListener(ListenerSelection); // brancher le listener a la liste  
    }

    public ImageIcon creerIcone(File fichier) {
      try {
        Image grande = ImageIO.read(fichier); // lire limage 
        return new ImageIcon(grande.getScaledInstance(90, 90, Image.SCALE_SMOOTH));// retricir et eclaircir limage avc L*H 90*90 (vu que lespace permit des cases c 100*100) ensuite la transformer en icon 
    } catch (Exception e) {
        System.err.println("Image illisible : " + fichier.getName()) ; return null ; } // exception si on arrive pas a lire limage
     } // exception si on arrive pas a lire limage }


    public void AfficherGrilleCentre(ArrayList<File> images){
        fichiers.clear();
        chemins.clear(); // remettre a 0 la liste des chemins de fichiers et la boite de données ou on mets la jlist 
        for (File image : images ) {
           ImageIcon icone = creerIcone(image) ;// fichier -> imageIcon
           if (icone != null) {
             fichiers.addElement(icone);// on rajoute chaque imageIcon a notre JListe pour quelle l'affiche
             chemins.add(image);// on remplie notre nouvelle liste de fichiers avec celle qu'on a recu de la fonction de recherche recursive
            }  
        }

    }

}
