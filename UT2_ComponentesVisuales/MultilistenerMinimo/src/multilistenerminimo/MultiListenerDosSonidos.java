package multilistenerminimo;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

// PRIMER OYENTE: Hace el primer pitido
public class MultiListenerDosSonidos extends JPanel implements ActionListener {

    public MultiListenerDosSonidos() {
        JButton boton1 = new JButton("1 Pitido");
        JButton boton2 = new JButton("2 Pitidos");

        add(boton1);
        add(boton2);

        // Botón 1: Solo avisa al primer oyente
        boton1.addActionListener(this);

        // Botón 2 (MULTILISTENER): Avisa a ambos oyentes
        // Botón 2: Primero registramos el segundoOyente y LUEGO 'this'
        // (Swing los ejecuta al revés: primero sonará 'this' y luego esperará 600ms para el segundo)
        boton2.addActionListener(segundoOyente);
        boton2.addActionListener(this);

    }

    // Acción del PRIMER OYENTE
    public void actionPerformed(ActionEvent e) {
        Toolkit.getDefaultToolkit().beep();
    }

    // SEGUNDO OYENTE: Espera 300ms para que no se solapen y lanza el segundo pitido
    ActionListener segundoOyente = new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            try {
                Thread.sleep(600); // Pausa de 0,3 segundos entre sonidos
            } catch (InterruptedException ex) {
            }
            Toolkit.getDefaultToolkit().beep();
        }
    };

    public static void main(String[] args) {
        JFrame frame = new JFrame("MultiListener");
        frame.add(new MultiListenerDosSonidos());
        frame.pack();
        frame.setVisible(true);
    }

}
