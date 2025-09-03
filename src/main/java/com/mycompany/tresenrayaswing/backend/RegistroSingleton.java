
package com.mycompany.tresenrayaswing.backend;

/**
 *
 * @author elvis
 */
public class RegistroSingleton {
    
    private static RegistroSingleton instancia;
    private Jugador jugador1;
    private Jugador jugador2;

    // consutructo privado
    private RegistroSingleton() {
    }

    public static RegistroSingleton getInstance() {
        if (instancia == null) {
            instancia = new RegistroSingleton();
        }
        return instancia;
    }

    // =======================
    // Métodos de jugadores
    // =======================
    public void setJugadores(Jugador j1, Jugador j2) {
        this.jugador1 = j1;
        this.jugador2 = j2;
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

}
