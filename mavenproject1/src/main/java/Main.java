
import Vehiculo.ConcreteVehiculo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ESTACION
 */
public class Main {

   
    public static void main(String[] args) {
      ConcreteVehiculo vehiculo = new ConcreteVehiculo("marca","modelo","tipo de motor");  
      vehiculo.mostrarInfo();
      
      ConcreteVehiculo vehiculoClon = (ConcreteVehiculo) vehiculo.clonar();
      vehiculoClon = new ConcreteVehiculo("AKT","2025","Gasolina");
      vehiculoClon.mostrarInfo();
      
      vehiculoClon = new ConcreteVehiculo("Toyota","2012","Diesel");
      vehiculoClon.mostrarInfo();
      
      vehiculoClon = new ConcreteVehiculo("Volvo","2025","Electrico");
      vehiculoClon.mostrarInfo();
    }
    
}
