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

public class CasillaButton extends JButton implements Runnable {

    private int fila;
    private int columna;
    private String valorOculto;
    private boolean descubierta = false;
    private CasillaButton pareja;
    private boolean inicio = false;

    @Override
    public void run() {
        try {
            if (inicio) {
                // Animación inicial
                Thread.sleep(1500);
                SwingUtilities.invokeLater(this::ocultar);
                inicio = false;
            } else {
                // Caso de error (par de cartas distintas)
                Thread.sleep(2000);
                SwingUtilities.invokeLater(() -> {
                    if (pareja != null) {
                        this.ocultar();
                        pareja.ocultar();
                        this.pareja = null;
                    }
                });
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public CasillaButton(int fila, int columna, String valor) {
        super("");
        this.fila = fila;
        this.columna = columna;
        this.valorOculto = valor;
        setFont(new Font("Arial", Font.BOLD, 24));
        setFocusPainted(false);
    }

    public String getValorOculto() { return valorOculto; }

    public void setPareja(CasillaButton otra) { this.pareja = otra; }

    public void mostrar() {
        if (!descubierta) setText(valorOculto);
    }

    public void ocultar() {
        if (!descubierta) setText("");
    }

    public void fijar() { descubierta = true; }

    public void marcarComoInicio() { inicio = true; }

}
