/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tresenrayaswing.simple;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 *
 * @author elvis
 */
public class TresEnRaya extends JFrame {
    
    private String[] jugadores = new String[2]; 
    private String[] simbolos = new String[2];  
    private String[][] tablero = new String[3][3]; 
    
    private JButton[][] botones = new JButton[3][3];
    private int turno = 0;

    public TresEnRaya(String jugador1, String jugador2, String simbolo1, String simbolo2) {
        jugadores[0] = jugador1;
        jugadores[1] = jugador2;
        simbolos[0] = simbolo1;
        simbolos[1] = simbolo2;

        setTitle("Tres en Raya");
        setSize(400, 400);
        setLayout(new GridLayout(3, 3));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        inicializarTablero();
    }

    private void inicializarTablero() {
        // Inicializamos tablero vacío
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = "";
                botones[i][j] = new JButton("");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 50));
                final int fila = i, columna = j;
                botones[i][j].addActionListener(e -> jugar(fila, columna));
                add(botones[i][j]);
            }
        }
    }

    private void jugar(int fila, int columna) {
        if (tablero[fila][columna].equals("")) {
            tablero[fila][columna] = simbolos[turno];
            botones[fila][columna].setText(simbolos[turno]);

            if (hayGanador()) {
                JOptionPane.showMessageDialog(this, "¡Ganó " + jugadores[turno] + "!");
                guardarResultado(jugadores[turno]); 
                reiniciarJuego();
            } else if (estaLleno()) {
                JOptionPane.showMessageDialog(this, "¡Empate!");
                guardarResultado("Empate");
                reiniciarJuego();
            } else {
                turno = (turno + 1) % 2;
            }
        }
    }

    private boolean hayGanador() {
        for (int i = 0; i < 3; i++) {
            // filas
            if (!tablero[i][0].equals("") && tablero[i][0].equals(tablero[i][1]) && tablero[i][1].equals(tablero[i][2]))
                return true;
            // columnas
            if (!tablero[0][i].equals("") && tablero[0][i].equals(tablero[1][i]) && tablero[1][i].equals(tablero[2][i]))
                return true;
        }
        // diagonales
        if (!tablero[0][0].equals("") && tablero[0][0].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][2]))
            return true;
        if (!tablero[0][2].equals("") && tablero[0][2].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][0]))
            return true;
        return false;
    }

    private boolean estaLleno() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (tablero[i][j].equals("")) return false;
        return true;
    }


    private void guardarResultado(String resultado) {
        try (FileWriter fw = new FileWriter("resultados.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("Resultado: " + resultado + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void reiniciarJuego() {
        turno = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = "";
                botones[i][j].setText("");
            }
    }

//    public static void main(String[] args) {
//        // Pantalla inicial con datos de jugadores
//        String jugador1 = JOptionPane.showInputDialog("Nombre del Jugador 1:");
//        String simbolo1 = JOptionPane.showInputDialog("Símbolo de " + jugador1 + " (X/O):");
//
//        String jugador2 = JOptionPane.showInputDialog("Nombre del Jugador 2:");
//        String simbolo2 = simbolo1.equals("X") ? "O" : "X"; // automático
//
//        TresEnRaya juego = new TresEnRaya(jugador1, jugador2, simbolo1, simbolo2);
//        juego.setVisible(true);
//    }
}

