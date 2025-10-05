package interfaz;

import javax.swing.*;
import java.awt.*;
import interfaz.panelescomponentes.*;

public class panelcomponentes extends JPanel {

    public panelcomponentes() {
        // 1. Crea la instancia de GridBagLayout
        GridBagLayout layout = new GridBagLayout();
        setLayout(layout);
        JLabel etiqueta = new JLabel("Componentes");
        GridBagConstraints gbc = new GridBagConstraints();

        colores colores = new colores();
        herramientas herramientas = new herramientas();
        JPanel figuras = new JPanel();
        colores.setBackground(Color.lightGray);
        herramientas.setBackground(Color.GREEN);
        figuras.setBackground(Color.red);
        add(herramientas);
        add(colores);
        add(figuras);

        gbc.gridx = 0; // Columna 0
        gbc.gridy = 0; // Fila 0
        gbc.weightx = 0.5; // Le damos la mitad del espacio horizontal
        gbc.weighty = 0.5; // Le damos la mitad del espacio vertical
        gbc.fill = GridBagConstraints.BOTH; // Le decimos que SE ESTIRE para ocupar su espacio
        add(colores, gbc);

        gbc.gridx = 1; // Columna 1
        gbc.gridy = 0; // Fila 0
        gbc.weightx = 0.5; // Le damos la mitad del espacio horizontal
        gbc.weighty = 0.5; // Le damos la mitad del espacio vertical
        gbc.fill = GridBagConstraints.BOTH; // Le decimos que SE ESTIRE para ocupar su espacio
        add(herramientas, gbc);

        gbc.gridx = 2; // Columna 1
        gbc.gridy = 0; // Fila 0
        gbc.weightx = 0.5; // Le damos la mitad del espacio horizontal
        gbc.weighty = 0.5; // Le damos la mitad del espacio vertical
        gbc.fill = GridBagConstraints.BOTH; // Le decimos que SE ESTIRE para ocupar su espacio
        add(figuras, gbc);

        // 4. Agrega el componente con sus restricciones. Ahora sí funciona.
        //add(etiqueta, gbc);
    }
    
}