package interfaz;

import javax.swing.JPanel;
import javax.swing.*;
import java.awt.*;

public class panelcomponentes extends JPanel {

    public panelcomponentes() {
        // 1. Crea la instancia de GridBagLayout
        GridBagLayout layout = new GridBagLayout();
        // 2. Establece ESTE layout en el panel
        setLayout(layout);
        JLabel etiqueta = new JLabel("Componentes");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        JPanel colores = new JPanel();
        JPanel herramientas = new JPanel();
        JPanel figuras = new JPanel();
        colores.setBackground(Color.lightGray);
        herramientas.setBackground(Color.GREEN);
        figuras.setBackground(Color.CYAN);
        add(herramientas);
        add(colores);
        add(figuras);
        // 4. Agrega el componente con sus restricciones. Ahora sí funciona.
        //add(etiqueta, gbc);
    }
    
}