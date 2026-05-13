/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg3;

/**
 *
 * @author rojas
 */
public class AutoUtilitario extends Auto{
    private final double capacidadCarga;
    private final double volumenCarga;
    
    public AutoUtilitario(String marca, String modelo, String color, double precio, Motor motor, double capacidadCarga, double volumenCarga){
        super(marca,modelo,color,precio,motor);
        this.capacidadCarga = capacidadCarga;
        this.volumenCarga = volumenCarga;
    }
    
    public void abrirMaletero(){
        System.out.println("Maletero abierto.");
    }
    
    @Override
    public void avanzar(int km) {
        System.out.println("El auto utilitario empieza a andar...");        
        super.avanzar(km); 
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg. Volumen de carga: " + volumenCarga + " m^3");
        super.mostrarInfo();
    }
}
