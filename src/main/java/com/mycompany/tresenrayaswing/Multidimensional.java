package com.mycompany.tresenrayaswing;

/**
 *
 * @author elvis
 */
public class Multidimensional {
    
    int[][] matriz = new int[3][3];
    int[][] tabla = { {1, 2}, {3, 4}, {5, 6} };

    // Declaración de un arreglo 3D de tamaño 2x3x4
    int[][][] cubo = new int[2][3][4];

    public void ejecucion() {
        // Asignación de un valor
        cubo[0][1][2] = 99;

        // Recorrido con for anidados
        for (int i = 0; i < cubo.length; i++) {
            for (int j = 0; j < cubo[i].length; j++) {
                for (int k = 0; k < cubo[i][j].length; k++) {
                    System.out.println("cubo[" + i + "][" + j + "][" + k + "] = " + cubo[i][j][k]);
                }
            }
        }
    }

}
