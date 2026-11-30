
package unicolistener;



import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

// UN ÚNICO OYENTE (this) para ambos botones
public class UnicoListenerDosSonidos extends JPanel implements ActionListener {

    // Declaramos los botones como atributos de la clase para que sean visibles en actionPerformed
    JButton boton1;
    JButton boton2;

    public UnicoListenerDosSonidos() {
        boton1 = new JButton("1 Pitido");
        boton2 = new JButton("2 Pitidos");

        add(boton1);
        add(boton2);

        // Ambos botones apuntan al MISMO oyente (this)
        boton1.addActionListener(this);
        boton2.addActionListener(this);
    }

    // Método único que recibe los eventos de ambos botones
    public void actionPerformed(ActionEvent e) {
        
        // Primer pitido común para ambos botones
        Toolkit.getDefaultToolkit().beep();

        // Comprobamos con e.getSource() si la fuente exacta fue boton2
        if (e.getSource() == boton2) {
            try { Thread.sleep(600); } catch (Exception ex) {}
            Toolkit.getDefaultToolkit().beep(); // Segundo pitido adicional
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Unico Listener con getSource");
        frame.add(new UnicoListenerDosSonidos());
        frame.pack();
        frame.setVisible(true);
    }
}
