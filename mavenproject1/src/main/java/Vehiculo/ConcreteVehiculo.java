/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehiculo;

/**
 *
 * @author ESTACION
 */
public class ConcreteVehiculo implements Protype{
    private String modelo;
    private String marca;
    private String motor;

    public ConcreteVehiculo(String marca, String modelo, String motor) {
        this.modelo = modelo;
        this.marca = marca;
        this.motor = motor;
    }
    
    @Override
    public Protype clonar() {
       return new ConcreteVehiculo(marca, modelo, motor);
    }
    
    public void mostrarInfo(){
        System.out.println("Vehiculo de marca "+marca+", modelo "+modelo+", con motor "+motor);
    }
}
