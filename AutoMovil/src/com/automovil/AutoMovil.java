/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/*@author Mariely Florian
 */
public class AutoMovil {
    
    // atributos privados
    private String Marca;
    private String color;
    private String placa;
    private String tipoTransmision;
  
    // constructor 
    public AutoMovil(String Marca, String color, String placa, String tipoTransmision) {
    System.out.println("Constructor de automovil");
    this.Marca = Marca;
    this.color = color;
    this.placa = placa;
    this.tipoTransmision = tipoTransmision;
    }
    
    // getter y setters
    public String getMarca(){
        return Marca;
    }
    
    public void setMarca(String Marca){
        this.Marca = Marca;
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
    public String getPlaca(){
        return placa;
    }
    
    public void setPlaca(String placa){
        this.placa = placa;
    }
    
    public String getTipoTransmision(){
        return tipoTransmision;
    }
    
    public void setTipoTransmision(String tipoTransmision){
        this.tipoTransmision = tipoTransmision;
    }
    
    // metodos
    public void encender(){
        System.out.println("El carro " + Marca + " de color " + color + " esta encendido");
    }
    
    public void apagar(){
        System.out.println("El carro " + Marca + " de la placa " + placa + " esta apagado");
    }
    
    public void acelerar(){
        System.out.println("El carro " + Marca + " del tipoTransmision " + tipoTransmision + " esta acelerando");
    }
    
    public void frenar(){
        System.out.println("El carro " + Marca + " esta frenando");
    }
  }
