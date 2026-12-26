package GUI;

import javax.swing.*;

import com.drew.imaging.ImageProcessingException;

import METADONNEES.* ;

import java.awt.event.* ;
import java.awt.* ;
import java.io.* ;
import java.awt.image.BufferedImage;


public class PanneauAffichage extends Panneau {
    private JFrame fenetre ; 
    private JLabel apercu ;
    private JTextArea infos ;
    private JButton boutonCacher ; 
    private JButton boutonExtraire ; 


    public PanneauAffichage(JFrame f ){
        super();
        this.setPreferredSize(new Dimension(330, 0)) ;
        this.fenetre = f ;

        apercu = new JLabel("Aucune image", SwingConstants.CENTER); // creer l'espace de l'apercu de la photo 
        apercu.setPreferredSize(new Dimension(300, 300));//reserver 200*220 pixels pour l'apercu 
        infos = new JTextArea();
        infos.setEditable(false); // ici jtextarea nest pas modifiable on affiche juste
        infos.setLineWrap(true); // retour a ligne activé  
        apercu.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));// Add border of 2 pixels thicnkness 

        boutonCacher = new JButton("Cacher");
        boutonCacher.setBackground(Color.LIGHT_GRAY);
        boutonExtraire = new JButton("Extraire");
        boutonExtraire.setBackground(Color.LIGHT_GRAY);
        JPanel boutons = new JPanel() ; // creer un panel pour mettre les deux bouton car le BorderLayout accepte quun composant par area
        boutons.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)) ;
        boutons.add(boutonCacher);
        boutons.add(boutonExtraire);

        add(apercu, BorderLayout.NORTH);//ajouter les composants au panel
        add(infos, BorderLayout.CENTER); // comme ca on pourra voir toute les informations
        add(boutons, BorderLayout.SOUTH);

        ListenerCacher(); // toujours brancher les listeners 
        ListenerExtraire();


    }

    private void ListenerCacher() {
        ActionListener ListenerCacher = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                // cacher
            }
        };
    }

    private void ListenerExtraire() {
        ActionListener ListenerExtraire = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                // extraire
            }
        };
    }

    public void afficherPhoto(File fichier){
        try{
        BufferedImage bufferedimage = ExtracteurMetadonnees.lireImage(fichier);

        Image reduite =  bufferedimage.getScaledInstance(250, 250, Image.SCALE_SMOOTH); // retricir limage 
        apercu.setText(fichier.getName()); // mettre le nom du fichier 
        apercu.setHorizontalTextPosition(SwingConstants.CENTER); // mettre le nom au milleu du jlabel 
        apercu.setVerticalTextPosition(SwingConstants.TOP); // mettre le nom au dessus de la photo
        apercu.setIcon(new ImageIcon(reduite)); // mettre limage icon dans le composant jlabel 

      }catch (IOException e) {
        JOptionPane.showMessageDialog(this,"Impossible de lire la photo : "+ JOptionPane.ERROR_MESSAGE); // une boite de dialogue derreur saffiche 
      }
    } 

    public void afficherInformations(File fichier){
        try{
          BufferedImage bufferedimage = ExtracteurMetadonnees.lireImage(fichier);
          ImageMeta image = ExtracteurMetadonnees.extraireDimensionsImage(bufferedimage, fichier);
          ExtracteurMetadonnees.extraireMetadonneesExif(fichier, image);   // lecture et extraction des metadonnes 
          
          infos.setText("Nom : " + fichier.getName()); // nom du fichier again
          infos.append(image.toString()); // affiche les metadonnes

        }catch (IOException | ImageProcessingException e) {
        JOptionPane.showMessageDialog(this,"Impossible de lire la photo : "+ JOptionPane.ERROR_MESSAGE); // une boite de dialogue derreur saffiche 
      }
       
    }

}
