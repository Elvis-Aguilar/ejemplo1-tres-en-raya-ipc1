
package com.mycompany.tresenrayaswing.UI;

/**
 *
 * @author elvis
 */
import javax.swing.*;

public class TresEnRayaFrame extends JFrame {
    public TresEnRayaFrame() {
        setTitle("Tres en Raya");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new PanelJuego());
    }
}
