/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tresenrayaswing;

import com.mycompany.tresenrayaswing.UI.Inicio;
import javax.swing.SwingUtilities;

/**
 *
 * @author elvis
 */
public class TresEnRayaSwing {

    public static void main(String[] args) {
       Inicio inicioFrame = new Inicio("hola");
       inicioFrame.setVisible(true);
       
//       SwingUtilities.invokeLater(() -> {
//            new Inicio().setVisible(true);
//        });
    }
}
