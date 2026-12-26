package GUI;

import javax.swing.*;
import java.awt.event.* ;
import java.awt.* ;

public class PanneauAffichage extends Panneau {
    private JFrame fenetre ; 
    private JLabel apercu ;
    private JTextArea infos ;
    private JButton boutonCacher ; 
    private JButton boutonExtraire ; 


    public PanneauAffichage(JFrame f ){
        super();
        this.fenetre = f ;

        apercu = new JLabel("Aucune image", SwingConstants.CENTER); // creer l'espace de l'apercu de la photo 
        apercu.setPreferredSize(new Dimension(200, 220));//reserver 200*220 pixels pour l'apercu 
        infos = new JTextArea();
        infos.setEditable(false); // ici jtextarea nest pas modifiable on affiche juste 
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
        add(infos, BorderLayout.CENTER);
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

}
