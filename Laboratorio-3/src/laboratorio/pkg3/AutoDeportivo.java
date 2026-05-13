/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg3;

/**
 *
 * @author rojas
 */
public class AutoDeportivo extends Auto{
    private final double velocidadMaxima;
    private final double aceleracion0a100;
    
    public AutoDeportivo(String marca, String modelo, String color, double precio, Motor motor, double velocidadMaxima, double aceleracion0a100){
        super(marca,modelo,color,precio,motor);
        this.velocidadMaxima = velocidadMaxima;
        this.aceleracion0a100 = aceleracion0a100;
    }
    
    public void acelerar(){
        System.out.println("El motor ruge!!!");
    }
    
    @Override
    public void avanzar(int km) {
        System.out.println("El auto deportivo acelera...");        
        super.avanzar(km); 
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Velocidad maxima: " + velocidadMaxima + " km/h. Aceleracion: " + aceleracion0a100 + " Sg.");
        super.mostrarInfo();
    }
}