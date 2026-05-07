/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author rojas
 */
public class Motor {
    private int kmRecorridos;
    private final double cc;
    private final int hp;
    
    public Motor(int kilometrosRecorridos, double cilindrada, int caballosFuerza) {
        this.kmRecorridos = kilometrosRecorridos;
        this.cc = cilindrada;
        this.hp = caballosFuerza;
    }
    
    public boolean requiereCambioAceite(int km){
        return km > 100000;
    }
    
    public void setKilometrosRecorridos(int kilometrosRecorridos) {
        this.kmRecorridos = kilometrosRecorridos;
    }
    
    public int getKmRecorridos() {
        return kmRecorridos;        
    }
    
    public double getCilindrada() {
        return cc;
    }

    public int getCaballosFuerza() {
        return hp;
    }
}
