
package performingcustompaintingv2;


import javax.swing.SwingUtilities;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class SwingPaintDemo2 {
   
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {  //Le dice a Java que ejecute createAndShowGUI() dentro de ese hilo seguro.
            public void run() {
                createAndShowGUI(); 
            }
        });
    }

    private static void createAndShowGUI() {
        System.out.println("Created GUI on EDT? "+
        SwingUtilities.isEventDispatchThread());
        JFrame f = new JFrame("Swing Paint Demo");  //Es la ventana principal del sistema operativo.
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new MyPanel());       //Mete el panel personalizado dentro de la ventana.
        f.pack();       //Calcula automáticamente el tamaño exacto de la ventana ajustándose al tamaño preferido de los componentes que tiene dentro (en lugar de poner medidas a mano con setSize).
        f.setVisible(true);
    }
}

class MyPanel extends JPanel {

    public MyPanel() {
        setBorder(BorderFactory.createLineBorder(Color.black));  //Le añade un borde negro de 1 píxel alrededor
    }

    public Dimension getPreferredSize() {
        return new Dimension(250,200);      // Sobrescribe este método para decirle a la ventana cuánto quieres que mida tu panel
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);       // Llama al método original del padre para limpiar el fondo del panel antes de dibujar encima. Si lo quitas, quedarían rastros visuales de dibujos anteriores.

        // Draw Text
        g.drawString("This is my custom Panel!",10,20);  //Usa el objeto Graphics (el "pincel") para escribir el texto en las coordenadas x = 10, y = 20 (contando desde la esquina superior izquierda).
    }  
}
