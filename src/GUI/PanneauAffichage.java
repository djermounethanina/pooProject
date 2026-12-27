package GUI;

import javax.imageio.ImageIO;
import javax.swing.*;

import com.drew.imaging.ImageProcessingException;

import METADONNEES.* ;
import STEG.Steganographie;
import CLI.ArgumentIncorrect;

import java.awt.event.* ;
import java.awt.* ;
import java.io.* ;
import java.awt.image.BufferedImage;


public class PanneauAffichage extends Panneau {
    private JFrame fenetre ; 
    private JLabel apercu ;
    private JTextArea infos ;
    private File fichierSelectionne ;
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
        infos.setWrapStyleWord(true);  // coupe entre les mots while retour a la ligne 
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
             try{
                fenetreCacher(fichierSelectionne);  // cacher le message
                }catch(IOException | ArgumentIncorrect e ){JOptionPane.showMessageDialog(PanneauAffichage.this, e.getMessage()); }
            }
        };

        boutonCacher.addActionListener(ListenerCacher);
    }

    private void ListenerExtraire() {
        ActionListener ListenerExtraire = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                try{
                 fenetreExtraire(fichierSelectionne);   
                }catch(IOException | ArgumentIncorrect e ){JOptionPane.showMessageDialog(PanneauAffichage.this, e.getMessage()); }
            }
        };
            boutonExtraire.addActionListener(ListenerExtraire);
    }

    public void afficherPhoto(File fichier){
        try{
        fichierSelectionne = fichier ;  // avoir le fichier pour avoir la reference pour lextraction et le codage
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
          fichierSelectionne = fichier ;  // avoir le fichier pour avoir la reference pour lextraction et le codage
          BufferedImage bufferedimage = ExtracteurMetadonnees.lireImage(fichier);
          ImageMeta image = ExtracteurMetadonnees.extraireDimensionsImage(bufferedimage, fichier);
          ExtracteurMetadonnees.extraireMetadonneesExif(fichier, image);   // lecture et extraction des metadonnes 
          
          infos.setText("Nom : " + fichier.getName()); // nom du fichier again
          infos.append(image.toString()); // affiche les metadonnes

        }catch (IOException | ImageProcessingException e) {
        JOptionPane.showMessageDialog(this,"Impossible de lire la photo : "+ e.getMessage()); // une boite de dialogue derreur saffiche 
      }
       
    }

    public void fenetreCacher(File fichierSelectionne ) throws IOException,ArgumentIncorrect { // ON UTILIE UNE JOPTIONPANE 
        BufferedImage bufferedimage = ExtracteurMetadonnees.lireImage(fichierSelectionne); //lire et charger limage en pixels
        if (!bufferedimage.getColorModel().hasAlpha()) {
            JOptionPane.showMessageDialog(this, "Impossible : l'image n'a pas de canal ALPHA"); // verifier si limage a le canal alpha
            return;
        }
        if (Steganographie.contientTag(bufferedimage)) {
         JOptionPane.showMessageDialog(this, "Impossible : l'image cache déjà un message"); // on verifie si limage est deja chiffré
          return;
        }
        String message = JOptionPane.showInputDialog(this, "Saisissez le message : ( pas d'accents (é, à, ç), de € ni d'emojis) ");
          
        if (message == null) {
          return; // cas ou lutilisateur a clique sur annuler
        }
        if (message.isEmpty() || message.chars().anyMatch(c -> c > 127)) {
          JOptionPane.showMessageDialog(this, "Message vide ou caracteres non acceptés"); // verifier si string est accepté ou pass 
          return;
        }

         Steganographie.cacherTexte(bufferedimage, message); // cacher le message
         File sortie = Steganographie.creerImagePng(bufferedimage, fichierSelectionne); // creer limage et la mettre dans le dossierhitorique 
         JOptionPane.showMessageDialog(this, "Message caché dans : " + sortie.getName());// afficher que c carré et que c fait 

    }

    public void fenetreExtraire(File fichierSelectionne) throws IOException, ArgumentIncorrect {
         BufferedImage bufferedimage = ExtracteurMetadonnees.lireImage(fichierSelectionne); // lire limage pour voit les pixels 

         if (!Steganographie.contientTag(bufferedimage)) { // verifie que la photo contient un message caché 
           JOptionPane.showMessageDialog(this, "Cette photo ne contient pas de message caché"); // sinon
            return;
        }
       String message = Steganographie.extraireTexte(bufferedimage).toString(); // mettre le message dans la string message 
       JOptionPane.showMessageDialog(this, "Message caché : " + message); // montrer le message cache
}

}

