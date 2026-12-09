//https://docs.oracle.com/javase/tutorial/uiswing/painting/step3.html

package performingcustompaintingv2;

import javax.swing.SwingUtilities;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseMotionAdapter;

public class SwingPaintDemo3 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        System.out.println("Created GUI on EDT? "
                + SwingUtilities.isEventDispatchThread());
        JFrame f = new JFrame("Swing Paint Demo");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new MyPanel());
        f.pack();
        f.setVisible(true);
    }
}

class MyPanel extends JPanel {

    private int squareX = 150; // posición inicial
    private int squareY = 50;  // posición inicial 
    private int squareW = 20;  // dimension horrizontal 
    private int squareH = 20;   // dimension vertical

    public MyPanel() {

        setBorder(BorderFactory.createLineBorder(Color.black));

        addMouseListener(new MouseAdapter() {   //Detecta cuando se hace clic (mousePressed). Se usa MouseAdapter (una clase auxiliar) para no tener que escribir todos los métodos vacíos de la interfaz MouseListener (como mouseEntered o mouseExited).
            public void mousePressed(MouseEvent e) {
                moveSquare(e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseAdapter() {  // Detecta cuando mueves el ratón manteniendo el botón pulsado (mouseDragged).
            public void mouseDragged(MouseEvent e) {
                moveSquare(e.getX(), e.getY());
            }
        });

    }

    private void moveSquare(int x, int y) {
        int OFFSET = 1;
        if ((squareX != x) || (squareY != y)) {
            // Llamar a repaint() sin parámetros redibuja todo el panel, lo cual es lento si la pantalla es grande.
            //1. Al pasarle coordenadas (repaint(x, y, ancho, alto)), defines un área de recorte (clip) para que Swing solo redibuje ese trocito de pantalla y no pierda tiempo con el resto.
            repaint(squareX, squareY, squareW + OFFSET, squareH + OFFSET);  //Marca como "sucia" la posición antigua del cuadrado. Al repintarla, super.paintComponent(g) la rellena con el color de fondo gris, "borrando" el cuadrado viejo.
            squareX = x;
            squareY = y;
            repaint(squareX, squareY, squareW + OFFSET, squareH + OFFSET); //Marca la posición nueva para dibujar ahí el cuadrado rojo.
        }   //Nota: El OFFSET = 1 se suma porque drawRect dibuja un borde de 1 píxel por fuera de las dimensiones exactas
    }       //1. Aunque el código llama a repaint dos veces en el mismo método, Swing no pinta dos veces. El gestor de repintado agrupa ambas zonas en una única operación gráfica en el Event Dispatch Thread (EDT) para evitar parpadeos y ahorrar procesador.


    public Dimension getPreferredSize() {
        return new Dimension(250, 200);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("This is my custom Panel!", 10, 20);
        g.setColor(Color.RED);
        g.fillRect(squareX, squareY, squareW, squareH); //dibuja un rectángulo relleno de rojo (fillRect) 
        g.setColor(Color.BLACK);
        g.drawRect(squareX, squareY, squareW, squareH); //le traza un borde negro encima (drawRect) usando las coordenadas actuales del cuadrado.

    }
}
