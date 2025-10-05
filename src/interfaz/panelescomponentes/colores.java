package interfaz.panelescomponentes;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;

public class colores extends JPanel {
       public colores (){
        
        GridLayout  layout = new GridLayout(2, 3, 5, 5);
        setLayout(layout);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        int weight = 10;
        
        JButton btnverde = new JButton();
        btnverde.setBackground(Color.GREEN);
        btnverde.setSize(weight,weight);
        add(btnverde);

        JButton btnazul = new JButton();
        btnazul.setBackground(Color.blue);
        btnazul.setSize(weight,weight);
        add(btnazul);

        JButton btnred  = new JButton();
        btnred.setBackground(Color.red);
        btnred.setSize(weight,weight);
        add(btnred);

        JButton btnrosa = new JButton();
        btnrosa.setBackground(Color.pink);
        btnrosa.setSize(weight,weight);
        add(btnrosa);

        JButton btncian = new JButton();
        btncian.setBackground(Color.cyan);
        btncian.setSize(weight,weight);
        add(btncian);

        JButton btngrey = new JButton();
        btngrey.setBackground(Color.gray);
        btngrey.setSize(weight,weight);
        add(btngrey);
       }
    
}
