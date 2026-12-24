package GUI;
import javax.swing.* ;
import java.awt.* ; 

public abstract class Panneau extends JPanel {
    
    public Panneau(){
        setLayout(new BorderLayout(10,10)); // mettre les espace entres les composants et les placer la ou ils doivent etre 
        setBackground(Color.WHITE); // metttre le blanc comme background color
        setBorder(BorderFactory.createEmptyBorder(10, 40 , 10, 40)) ; // modifier la marge qui s'applique sur tout les composants du panel (top , left , bottom , right )
    }
    // couleur du fond and modifications n shit
}
