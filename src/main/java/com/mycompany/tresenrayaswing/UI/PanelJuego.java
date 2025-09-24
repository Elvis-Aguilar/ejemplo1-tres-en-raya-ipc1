package com.mycompany.tresenrayaswing.UI;

/**
 *
 * @author elvis
 */

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class PanelJuego extends JPanel {

    private CasillaButton[][] botones = new CasillaButton[6][6];
    private CasillaButton primeraSeleccion = null;
    private CasillaButton segundaSeleccion = null;

    private int turno = 1;
    private JLabel lblTurno;

    public PanelJuego() {
        setLayout(new BorderLayout());

        // Panel del tablero
        JPanel panelTablero = new JPanel(new GridLayout(6, 6));

        // Obtener las letras ya mezcladas
        String[] letras = inicializarLetras();

        // Crear los botones y colocarlos en el tablero
        int index = 0;
        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 6; col++) {
                CasillaButton btn = new CasillaButton(fila, col, letras[index++]);
                botones[fila][col] = btn;

                // Cuando se hace clic, se ejecuta "jugar"
                btn.addActionListener(e -> jugar(btn));

                panelTablero.add(btn);
            }
        }

        // Panel del estado (parte inferior)
        JPanel panelEstado = new JPanel();
        lblTurno = new JLabel("Preparando juego...");
        panelEstado.add(lblTurno);

        add(panelTablero, BorderLayout.CENTER);
        add(panelEstado, BorderLayout.SOUTH);

        // Animación inicial (mostrar todas y luego ocultarlas poco a poco)
        mostrarCartasInicio();
    }

    /**
     * Genera un arreglo con pares de letras (A–R), luego las mezcla.
     */
    private String[] inicializarLetras() {
        String[] letras = new String[36]; // tablero de 36 posiciones
        int index = 0;

        // generar 18 pares (A–R)
        for (char c = 'A'; c < 'A' + 18; c++) {
            letras[index++] = String.valueOf(c);
            letras[index++] = String.valueOf(c);
        }

        // mezclar las letras
        Random random = new Random();
        for (int i = 0; i < letras.length; i++) {
            int j = random.nextInt(letras.length);
            String temp = letras[i];
            letras[i] = letras[j];
            letras[j] = temp;
        }

        return letras;
    }

    /**
     * Muestra todas las cartas al inicio por 1 segundo,
     * y luego las va ocultando una por una.
     */
    private void mostrarCartasInicio() {
        // Primero, mostrar todas las cartas
        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 6; col++) {
                botones[fila][col].mostrar();
            }
        }

        // usar un hilo para manejar la animación
        new Thread(() -> {
            try {
                // Luego ocultarlas una por una
                for (int fila = 0; fila < 6; fila++) {
                    for (int col = 0; col < 6; col++) {
                        CasillaButton btn = botones[fila][col];
                        btn.marcarComoInicio();

                        Thread hilo = new Thread(btn);
                        hilo.start();

                        Thread.sleep(150); // pequeño delay entre cada carta
                    }
                }

                // actualizar la etiqueta en el hilo principal de Swing
                SwingUtilities.invokeLater(() -> lblTurno.setText("Turno del Jugador 1"));

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    /**
     * Lógica principal del juego:
     * - Primera carta seleccionada se guarda.
     * - Segunda carta seleccionada se compara.
     * - Si son iguales, se fijan.
     * - Si no, se ocultan después.
     */
    private void jugar(CasillaButton btn) {
        // Si ya está descubierta, no hacer nada
        if (!btn.getText().equals("")) return;

        btn.mostrar();

        // Primera selección
        if (primeraSeleccion == null) {
            primeraSeleccion = btn;
            return;
        }

        // Segunda selección
        if (segundaSeleccion == null && btn != primeraSeleccion) {
            segundaSeleccion = btn;

            // Si son iguales → se quedan fijas
            if (primeraSeleccion.getValorOculto().equals(segundaSeleccion.getValorOculto())) {
                primeraSeleccion.fijar();
                segundaSeleccion.fijar();
            } else {
                // Si no son iguales → ocultarlas con un hilo
                primeraSeleccion.setPareja(segundaSeleccion);
                segundaSeleccion.setPareja(primeraSeleccion);

                Thread hilo = new Thread(primeraSeleccion);
                hilo.start();
            }

            // Reiniciar selección
            primeraSeleccion = null;
            segundaSeleccion = null;

            // Cambiar de turno
            cambiarTurno();
        }
    }

    /**
     * Alterna el turno entre Jugador 1 y Jugador 2.
     */
    private void cambiarTurno() {
        turno = (turno == 1) ? 2 : 1;
        lblTurno.setText("Turno del Jugador " + turno);
    }
}
