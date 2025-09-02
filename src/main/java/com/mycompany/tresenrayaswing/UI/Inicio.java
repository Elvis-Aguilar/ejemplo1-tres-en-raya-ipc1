package com.mycompany.tresenrayaswing.UI;

import com.mycompany.tresenrayaswing.backend.Jugador;
import com.mycompany.tresenrayaswing.backend.RegistroSingleton;
import java.awt.GridBagLayout;
import javax.swing.JOptionPane;

/**
 *
 * @author elvis
 */
public class Inicio extends javax.swing.JFrame {

    private RegistroSingleton registro;

    public Inicio() {
        initComponents();
        this.jPanelContendor.setLayout(new GridBagLayout());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelContendor = new javax.swing.JPanel();
        jPanelForm = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        NickName1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Nickname2 = new javax.swing.JTextField();
        jButtonIngresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Juego Tres en Raya");
        setExtendedState(6);
        setFont(new java.awt.Font("Adwaita Mono", 1, 12)); // NOI18N

        jPanelContendor.setBackground(new java.awt.Color(204, 255, 255));
        jPanelContendor.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jPanelForm.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setText("Registrate");

        NickName1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NickName1ActionPerformed(evt);
            }
        });

        jLabel2.setText("NickName J1");

        jLabel3.setText("NickName J2");

        Nickname2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Nickname2ActionPerformed(evt);
            }
        });

        jButtonIngresar.setText("Ingresar");
        jButtonIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonIngresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelFormLayout = new javax.swing.GroupLayout(jPanelForm);
        jPanelForm.setLayout(jPanelFormLayout);
        jPanelFormLayout.setHorizontalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(190, 190, 190))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormLayout.createSequentialGroup()
                        .addComponent(jButtonIngresar)
                        .addGap(183, 183, 183))))
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NickName1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Nickname2, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(51, 51, 51))
        );
        jPanelFormLayout.setVerticalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addGap(32, 32, 32)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(8, 8, 8)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NickName1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Nickname2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                .addComponent(jButtonIngresar)
                .addGap(62, 62, 62))
        );

        javax.swing.GroupLayout jPanelContendorLayout = new javax.swing.GroupLayout(jPanelContendor);
        jPanelContendor.setLayout(jPanelContendorLayout);
        jPanelContendorLayout.setHorizontalGroup(
            jPanelContendorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelContendorLayout.createSequentialGroup()
                .addGap(227, 227, 227)
                .addComponent(jPanelForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(285, Short.MAX_VALUE))
        );
        jPanelContendorLayout.setVerticalGroup(
            jPanelContendorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelContendorLayout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(jPanelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(79, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelContendor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelContendor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NickName1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NickName1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NickName1ActionPerformed

    private void Nickname2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Nickname2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Nickname2ActionPerformed

    private void jButtonIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonIngresarActionPerformed

//        if (this.NickName1.getText().isEmpty()) { // si esta vacio, longitud 0
//            JOptionPane.showMessageDialog(this, "Ingrese el Nickname del jugador 1");
//        }
//
//        if (this.NickName1.getText().isBlank()) { // valida espacio o tabs --> mas recomendado
//            JOptionPane.showMessageDialog(this, "nickname no puede ser solo espacios");
//        }
//
//        if (this.Nickname2.getText().isBlank()) { // valida espacio o tabs --> mas recomendado
//            JOptionPane.showMessageDialog(this, "Ingrese el Nickname del jugador 2");
//        }
        // mas validaciones
        String nick1 = this.NickName1.getText();
        String nick2 = this.Nickname2.getText();

        if (nick1.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingrese el Nickname del jugador 1");
            return;
        }

        if (nick2.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingrese el Nickname del jugador 2");
            return;
        }

        Jugador jugador1 = new Jugador(nick1, 0, "X");
        Jugador jugador2 = new Jugador(nick2, 0, "O");

        // Guardarlos en el Singleton
        registro = RegistroSingleton.getInstance();
        registro.setJugadores(jugador1, jugador2);

//        JOptionPane.showMessageDialog(this, "Jugadores registrados:\n"
//                + jugador1.getNickName() + "\n"
//                + jugador2.getNickName());
//        new TresEnRayaFrame().setVisible(true);
//        dispose();

        new JuegoJFrame().setVisible(true);
        dispose();

    }//GEN-LAST:event_jButtonIngresarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NickName1;
    private javax.swing.JTextField Nickname2;
    private javax.swing.JButton jButtonIngresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanelContendor;
    private javax.swing.JPanel jPanelForm;
    // End of variables declaration//GEN-END:variables
}
