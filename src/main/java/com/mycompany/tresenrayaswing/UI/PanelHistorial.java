/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tresenrayaswing.UI;

import com.mycompany.tresenrayaswing.backend.GestorResultados;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author elvis
 */
public class PanelHistorial extends JPanel {

    private JTable tabla;
    private DefaultTableModel modelo;

    public PanelHistorial() {
        setLayout(new BorderLayout());

        // Columnas
        String[] columnas = {"Jugador", "Figura", "Resultado"};
        modelo = new DefaultTableModel(columnas, 0);

        // Tabla
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        GestorResultados.cargarDatos(modelo);
    }

}
