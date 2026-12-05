package beeperminimo;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class beeperMinimo extends JPanel implements ActionListener {
    
  
    public beeperMinimo() {
        JButton button = new JButton("Click Me");
        add(button);    //mete el botón físicamente dentro del panel visual (JPanel) para que pueda verse en pantalla.
        button.addActionListener(this); //.addActionListener(...) establece quien recibe el aviso, en este caso el propio elemento (this)
    }

    public void actionPerformed(ActionEvent e) {
        Toolkit.getDefaultToolkit().beep(); //el método .beep() únicamente emite un sonido de alerta básico del sistema operativo (un pitido corto)
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame(); //crea la ventana principal del programa
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // PROPIEDAD SIMPLE: Define que el programa termine al cerrar la ventana
        frame.add(new beeperMinimo()); //añade el boton a la ventana principal con la funcion de escuchante y receptor del evento
        frame.pack();       //Calcula automáticamente el tamaño exacto de la ventana (JFrame) ajustándola al tamaño mínimo necesario para que quepan todos los componentes que tiene dentro.
        frame.setVisible(true); //es la orden final que dibuja la ventana en pantalla.
    }
    
}
