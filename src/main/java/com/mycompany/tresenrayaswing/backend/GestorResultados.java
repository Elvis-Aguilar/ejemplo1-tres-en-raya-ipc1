/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tresenrayaswing.backend;


import java.io.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author elvis
 */
public class GestorResultados {
    private static final String FILE_NAME = "resultados.txt";

    public static void guardarResultado(Jugador jugador, String resultado) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true); // try con recursos
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("Resultado: " + jugador.getNickName() + ";" + jugador.getFigura() + ";" + resultado + "\n");
        } catch (IOException e) {
            // jpane.mesa 'no se pudo leer archio'
            e.printStackTrace();
        }
    }

    // Para empates
    public static void guardarEmpate() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("Resultado: ---No---; ---No---;Empate\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    // Lectura
    public static void cargarDatos(DefaultTableModel modelo) {
        File archivo = new File("resultados.txt");
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) { // ulima
                // ejemplo en archivo: 
                if (linea.startsWith("Resultado:")) {
                    // separar datos
                    String[] partes = linea.replace("Resultado: ", "").split(";");
                    // 
                    if (partes.length == 3) {
                        modelo.addRow(new Object[]{partes[0], partes[1], partes[2]});
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}

