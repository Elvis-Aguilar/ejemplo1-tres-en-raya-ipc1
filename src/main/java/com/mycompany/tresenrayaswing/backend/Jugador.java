
package com.mycompany.tresenrayaswing.backend;

/**
 *
 * @author elvis
 */
public class Jugador {
    private String nickName;
    private int movimientos;
    private String figura;
    
    public Jugador(){
        
    }

    public Jugador(String nickName, int movimientos, String figura) {
        this.nickName = nickName;
        this.movimientos = movimientos;
        this.figura = figura;
    }
    
    // funcion de incrmentar moviento
    public void incrementarMovimientos() { 
        this.movimientos++; 
    }
    
    public int getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(int movimientos) {
        this.movimientos = movimientos;
    }

    public String getFigura() {
        return figura;
    }

    public void setFigura(String figura) {
        this.figura = figura;
    }
    

    public String getNickName() {
        return nickName;
    }


    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    @Override
    public String toString() {
        return "Jugador{" + "nickName=" + nickName + ", movimientos=" + movimientos + ", figura=" + figura + '}';
    }
    
}
