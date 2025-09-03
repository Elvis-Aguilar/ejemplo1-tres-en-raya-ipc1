package com.mycompany.tresenrayaswing.UI;

/**
 *
 * @author elvis
 */
import com.mycompany.tresenrayaswing.backend.GestorResultados;
import com.mycompany.tresenrayaswing.backend.Jugador;
import com.mycompany.tresenrayaswing.backend.RegistroSingleton;
import javax.swing.*;
import java.awt.*;

public class PanelJuego extends JPanel {

    // tarea dimacio, recibir tamanio
    private CasillaButton[][] botones = new CasillaButton[3][3];
    private String[][] tablero = new String[3][3];
    private int turno = 0;

    private JLabel lblTurno;
    private JLabel lblJugador1;
    private JLabel lblJugador2;

    private Jugador j1, j2;

    public PanelJuego() {
        setLayout(new BorderLayout());

        RegistroSingleton registro = RegistroSingleton.getInstance();
        j1 = registro.getJugador1();
        j2 = registro.getJugador2();

        // Panel superior - datos jugadores
        JPanel panelInfo = new JPanel(new GridLayout(1, 2));
        lblJugador1 = new JLabel(j1.getNickName() + " (" + j1.getFigura() + ") - Movs: 0");
        lblJugador2 = new JLabel(j2.getNickName() + " (" + j2.getFigura() + ") - Movs: 0");
        panelInfo.add(lblJugador1);
        panelInfo.add(lblJugador2);

        // Panel central - tablero
        JPanel panelTablero = new JPanel(new GridLayout(3, 3));
        for (int i = 0; i < 3; i++) {//2
            for (int j = 0; j < 3; j++) { // 2, 2
                tablero[i][j] = ""; // 1,0
                botones[i][j] = new CasillaButton(i, j);//01
                botones[i][j].addActionListener(e -> jugar((CasillaButton) e.getSource()));
                panelTablero.add(botones[i][j]);
            }
        }

        // Panel inferior - turno
        JPanel panelEstado = new JPanel();
        lblTurno = new JLabel("Turno de: " + j1.getNickName());
        panelEstado.add(lblTurno);

        add(panelInfo, BorderLayout.NORTH);
        add(panelTablero, BorderLayout.CENTER);
        add(panelEstado, BorderLayout.SOUTH);
    }

    // 
    private void jugar(CasillaButton btn) {
        int fila = btn.getFila();
        int col = btn.getColumna();

        if (tablero[fila][col].equals("")) {
            Jugador actual = turno == 0 ? j1 : j2;
            tablero[fila][col] = actual.getFigura();
            btn.setText(actual.getFigura());
            actual.incrementarMovimientos();

            actualizarLabels();

            if (hayGanador()) {
                JOptionPane.showMessageDialog(this, "¡Ganó " + actual.getNickName() + "!");
                GestorResultados.guardarResultado(actual, "Ganó");
                reiniciarJuego();
            } else if (estaLleno()) {
                JOptionPane.showMessageDialog(this, "¡Empate!");
                GestorResultados.guardarEmpate();
                reiniciarJuego();
            } else {
                turno = (turno + 1) % 2;
                lblTurno.setText("Turno de: " + (turno == 0 ? j1.getNickName() : j2.getNickName()));
            }
        }else{
            //jome.
        }
    }

    private void actualizarLabels() {
        lblJugador1.setText(j1.getNickName() + " (" + j1.getFigura() + ") - Movs: " + j1.getMovimientos());
        lblJugador2.setText(j2.getNickName() + " (" + j2.getFigura() + ") - Movs: " + j2.getMovimientos());
    }

    private boolean hayGanador() {
        for (int i = 0; i < 3; i++) {
            // combinancions esticos
            if (!tablero[i][0].equals("") && tablero[i][0].equals(tablero[i][1]) && tablero[i][1].equals(tablero[i][2])) {
                return true;
            }
            if (!tablero[0][i].equals("") && tablero[0][i].equals(tablero[1][i]) && tablero[1][i].equals(tablero[2][i])) {
                return true;
            }
        }
        if (!tablero[0][0].equals("") && tablero[0][0].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][2])) {
            return true;
        }
        if (!tablero[0][2].equals("") && tablero[0][2].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][0])) {
            return true;
        }
        return false;
    }

    private boolean estaLleno() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j].equals("")) {
                    return false;
                }
            }
        }
        return true;
    }

    private void reiniciarJuego() {
        turno = 0;
        j1 = new Jugador(j1.getNickName(), 0, j1.getFigura());
        j2 = new Jugador(j2.getNickName(), 0, j2.getFigura());

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = "";
                botones[i][j].setText("");
            }
        }
        actualizarLabels();
        lblTurno.setText("Turno de: " + j1.getNickName());
    }
}
