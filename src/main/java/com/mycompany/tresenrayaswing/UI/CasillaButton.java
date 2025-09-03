/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tresenrayaswing.UI;

/**
 *
 * @author elvis
 */
import javax.swing.*;
import java.awt.*;

public class CasillaButton extends JButton {
    
    //
    private int fila;
    private int columna;

    public CasillaButton(int fila, int columna) {
        super("");
        this.fila = fila;
        this.columna = columna;
        setFont(new Font("Arial", Font.BOLD, 50));
        setFocusPainted(false);
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }
}
