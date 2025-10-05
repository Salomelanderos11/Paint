package interfaz;

import javax.swing.JFrame;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        // --- CONFIGURACIÓN DE LA VENTANA PRINCIPAL ---
        JFrame mainFrame = new JFrame("División de Paneles");
        mainFrame.setSize(800, 600);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);

        // --- LAYOUT Y CONSTRAINTS ---
        GridBagLayout layout = new GridBagLayout();
        mainFrame.setLayout(layout);
        GridBagConstraints gbc = new GridBagConstraints();

        // --- CREACIÓN Y CONFIGURACIÓN DE PANELES ---
        panelcomponentes panelComponentes = new panelcomponentes();
        panelienzo panelLienzo = new panelienzo();
        
        
        gbc.gridx = 0;  
        gbc.gridy = 0;  
        gbc.weightx = 1.0; 
        gbc.weighty = 0.2; 
        gbc.fill = GridBagConstraints.BOTH;
        mainFrame.add(panelComponentes, gbc);

        
        gbc.gridx = 0;  
        gbc.gridy = 1;   
        gbc.weightx = 1.0;
        gbc.weighty = 0.8; 
        gbc.fill = GridBagConstraints.BOTH;
        mainFrame.add(panelLienzo, gbc);

        // --- HACER VISIBLE LA VENTANA ---
        mainFrame.setVisible(true);
    }
}