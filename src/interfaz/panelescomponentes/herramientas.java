package interfaz.panelescomponentes;
import javax.swing.*;
import java.awt.*;

public class herramientas extends JPanel {
    public herramientas(){
        GridLayout  layout = new GridLayout(2, 3, 5, 5);
        setLayout(layout);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        int weight = 20;
        ImageIcon imgBorradorOriginal = new ImageIcon(getClass().getResource("/imgs/borrador.png"));
        ImageIcon imgPuntaOriginal = new ImageIcon(getClass().getResource("/imgs/punta.png"));
        ImageIcon imgLapizOriginal = new ImageIcon(getClass().getResource("/imgs/lapiz.png"));
        ImageIcon imgPincelOriginal = new ImageIcon(getClass().getResource("/imgs/pincel.png"));
        ImageIcon imgRellenoOriginal = new ImageIcon(getClass().getResource("/imgs/relleno.png"));
        ImageIcon imgMarcadorOriginal = new ImageIcon(getClass().getResource("/imgs/marcador.png"));

        // Redimensiona cada ícono usando la función auxiliar
        ImageIcon imgborrador = redimensionarIcono(imgBorradorOriginal, weight, weight);
        ImageIcon imgpunta = redimensionarIcono(imgPuntaOriginal, weight, weight);
        ImageIcon imglapiz = redimensionarIcono(imgLapizOriginal, weight, weight);
        ImageIcon imgpincel = redimensionarIcono(imgPincelOriginal, weight, weight);
        ImageIcon imgrelleno = redimensionarIcono(imgRellenoOriginal, weight, weight);
        ImageIcon imgmarcador = redimensionarIcono(imgMarcadorOriginal, weight, weight);

        JButton borrador = new JButton("", imgborrador);
        borrador.setBackground(Color.GREEN);
        borrador.setMaximumSize(new Dimension(weight, weight));
        add(borrador);

        JButton lapiz = new JButton("", imglapiz);
        lapiz.setBackground(Color.blue);
        lapiz.setMaximumSize(new Dimension(weight, weight));
        add(lapiz);

        JButton relleno  = new JButton("", imgrelleno);
        relleno.setBackground(Color.red);
        relleno.setMaximumSize(new Dimension(weight, weight));
        add(relleno);

        JButton marcador = new JButton("", imgmarcador);
        marcador.setBackground(Color.pink);
        marcador.setMaximumSize(new Dimension(weight, weight));
        add(marcador);

        JButton punta = new JButton("", imgpunta);
        punta.setBackground(Color.cyan);
        punta.setMaximumSize(new Dimension(weight, weight));
        add(punta);

        JButton pincel = new JButton("", imgpincel);
        pincel.setBackground(Color.gray);
        pincel.setMaximumSize(new Dimension(weight, weight));
        add(pincel);
    }

    // Este método toma un ícono y las nuevas dimensiones, y devuelve un ícono escalado.
public ImageIcon redimensionarIcono(ImageIcon icono, int ancho, int alto) {
    Image imagen = icono.getImage();
    Image imagenRedimensionada = imagen.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
    return new ImageIcon(imagenRedimensionada);
}
    
}
