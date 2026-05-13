/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg3;

/**
 *
 * @author rojas
 */
public class AutoFamiliar extends Auto {
    private final int cantidadPuertas;
    private final int cantidadAsientos;
    
    public AutoFamiliar(String marca, String modelo, String color, double precio, Motor motor, int cantidadPuertas, int cantidadAsientos){
        super(marca,modelo,color,precio,motor);
        this.cantidadPuertas = cantidadPuertas;
        this.cantidadAsientos = cantidadAsientos;        
    }
    
    public void tocarBocina(){
        System.out.println("Beep Beep!!!...");
    }
    
    @Override
    public void avanzar(int km) {
        System.out.println("El auto familiar se desplaza con cuidado...");        
        super.avanzar(km); 
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Cantidad de puertas: " + cantidadPuertas + " Cantidad de Asientos: " + cantidadAsientos);
        super.mostrarInfo();
    }
}
