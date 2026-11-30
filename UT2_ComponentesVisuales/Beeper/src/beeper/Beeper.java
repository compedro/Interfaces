package beeper;

/*
 * Copyright (c) 1995, 2008, Oracle and/or its affiliates. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *   - Redistributions of source code must retain the above copyright
 *     notice, this list of conditions and the following disclaimer.
 *
 *   - Redistributions in binary form must reproduce the above copyright
 *     notice, this list of conditions and the following disclaimer in the
 *     documentation and/or other materials provided with the distribution.
 *
 *   - Neither the name of Oracle or the names of its
 *     contributors may be used to endorse or promote products derived
 *     from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS
 * IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
 * PURPOSE ARE DISCLAIMED.  IN NO EVENT SHALL THE COPYRIGHT OWNER OR
 * CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 * EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 * PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR
 * PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF
 * LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING
 * NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
 /*
 * Beeper.java requires no other files.
 */
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// La clase hereda de JPanel (es un contenedor visual) e implementa ActionListener (es el OYENTE)
public class Beeper extends JPanel implements ActionListener {
    
    // Declaración de la FUENTE del evento (el componente con el que interactuará el usuario)
    JButton button;

    public Beeper() {
        // Asigna el gestor de diseño BorderLayout al panel
        super(new BorderLayout());
        
        // Instancia la FUENTE del evento y le asigna su texto inicial
        button = new JButton("Click Me");
        
        // PROPIEDAD SIMPLE: Define el tamaño preferido del botón (un único objeto Dimension)
        button.setPreferredSize(new Dimension(200, 80));
        
        // Añade el botón al centro del panel
        add(button, BorderLayout.CENTER);
        
        // REGISTRO DEL OYENTE: Conecta la Fuente (button) con el Oyente (this, la clase Beeper)
        button.addActionListener(this);
    }

    // MÉTODO DE RESPUESTA: Se ejecuta automáticamente cuando el Oyente recibe el EVENTO (ActionEvent e)
    public void actionPerformed(ActionEvent e) {
        // Acción que se desencadena: emite un pitido del sistema
        Toolkit.getDefaultToolkit().beep();
    }

    private static void createAndShowGUI() {
        // Crea la ventana principal de la aplicación
        JFrame frame = new JFrame("Beeper");
        
        // PROPIEDAD SIMPLE: Define que el programa termine al cerrar la ventana
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crea una instancia de nuestro panel Beeper (que contiene el botón y la lógica del evento)
        JComponent newContentPane = new Beeper();
        
        // PROPIEDAD SIMPLE (boolean): Indica que el panel debe pintar todos sus píxeles de fondo
        newContentPane.setOpaque(true); 
        
        // PROPIEDAD SIMPLE: Establece nuestro panel como el contenido principal de la ventana
        frame.setContentPane(newContentPane);

        // Ajusta automáticamente el tamaño de la ventana al tamaño preferido de sus componentes (200x80)
        frame.pack();
        
        // PROPIEDAD SIMPLE (boolean): Hace visible la ventana en pantalla
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        // Arranca la interfaz en el hilo despachador de eventos (EDT) para evitar bloqueos al escuchar acciones
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}