
package com.denis.appcontactos.main;

/**
 *
 * @author denis
 */
import com.denis.appcontactos.vista.VistaContactos;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppContactos {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Agenda de Contactos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new VistaContactos());
            frame.setSize(850, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
