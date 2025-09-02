
package com.mycompany.tresenrayaswing;

/**
 *
 * @author elvis
 */
public class EjemploMemoriaEstatica {
    
    // final -- si es memoria estatica, sino es referencia estatica
    private static String nombre = "Elvis";
    //PI
    
    
    
    // Setter
    public static void cambiarNombre(String nuevoNombre) {
        EjemploMemoriaEstatica.nombre = nuevoNombre;
    }
    
    
}
