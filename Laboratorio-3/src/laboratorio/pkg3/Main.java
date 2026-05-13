/*
Concesionaria de Autos - Herencia
A partir del proyecto anterior, la concesionaria desea ampliar su sistema para clasificar los vehículos según su tipo.

Requisitos:
    Modificar la clase Auto para que funcione como superclase.
        Mantener los atributos originales
        Constructor vacio.
        Constructor que inicialice todos los atributos.
        Método avanzar(km) que avanza los kilómetros indicados por parámetro y los acumula en el motor.
        Método mostrarInfo() que muestre los datos del auto por consola.
    Crear las siguientes subclases:
        AutoFamiliar
        AutoUtilitario
        AutoDeportivo
    Cada subclase debe:
        Tener al menos un atributo propio (por ejemplo: cantidad de puertas, capacidad de carga, velocidad máxima, si tiene turbo, capacidad de carga, si es 4x4, etc.).
        Escribir al menos un método propio.
        Sobrescribir algún método (por ejemplo, toString() o avanzar() si se desea comportamiento específico).
    En el main:
        Crear un ArrayList<Auto> que contenga instancias de las distintas subclases.
        Recorrer la lista y mostrar la información de cada objeto (evidenciando el uso de polimorfismo).
 */
package laboratorio.pkg3;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author rojas
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        ArrayList <Auto> listaAutos = new ArrayList<>();
        Motor motorhib =  new Motor( 40000, 2.0, 165);
        Motor motoclas = new Motor( 65000, 1.8, 140); 
        Motor motorsuv = new Motor( 68000, 1.5, 180);
        
        Auto familiar = new AutoFamiliar( "Toyota", "Prius", "blanco", 42000, motorhib, 5, 5);
        Auto utilitario = new AutoUtilitario( "Volskwagen", "Gol", "Azul", 38000, motoclas, 1500, 1000);
        Auto deportivo = new AutoDeportivo( "Honda", "CR-V", "Verde" , 55000, motorsuv, 250, 5);
        
        listaAutos.add(familiar);
        listaAutos.add(utilitario);
        listaAutos.add(deportivo);
        int opcion;
        
        do {
            System.out.println("####1.Toyota (kms actuales : " + listaAutos.get(0).motor.getKmRecorridos() + "km)" );
            System.out.println("####2.Volskwagen (kms actuales : " + listaAutos.get(1).motor.getKmRecorridos() + "km)" );
            System.out.println("####3.Honda (kms actuales : " + listaAutos.get(2).motor.getKmRecorridos() + "km)" );
            System.out.println("####0.Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
        
            while(opcion < 0 || opcion > 3){
                System.out.println("ERROR: Opcion invalida");
                System.out.print("Opcion: ");
                opcion = sc.nextInt();
            }
            
            if (opcion != 0) {
                System.out.println("\nIngrese kilometros recorridos para el " +  listaAutos.get(opcion-1).getMarca() + " " + listaAutos.get(opcion-1).getModelo() + "(actuales " + listaAutos.get(opcion-1).motor.getKmRecorridos()+"km): ");       
                int dato = sc.nextInt();
  
                listaAutos.get(opcion-1).avanzar(dato);
            
                System.out.println("----------------------------------------------------------\n");
            }else{
                System.out.println("\nSaliendo...");
            }
                                    
        } while (opcion != 0);
        
        
        // Informacion de cada Auto
        
        System.out.println("\nInformación de cada Auto:\n");        
        for (Auto e : listaAutos) {
            if (e != null) {
                e.mostrarInfo();
                System.out.println("----------------------------------------------------------");
            }
        }
                
        sc.close();
    }
            
}
