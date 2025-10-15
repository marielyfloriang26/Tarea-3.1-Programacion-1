/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/*@author Mariely Florian */
public class HondaCivic extends AutoMovil {
    
    public HondaCivic(String Marca, String color, String placa, String tipoTransmision) {
    super(Marca, color, placa, tipoTransmision);
    System.out.println("Constructor de HondaCivic");
    }

// Sobrescribir el método acelerar
    @Override
    public void acelerar() {
        System.out.println("El Honda Civic acelera rapidamente");
    }

    // Sobrescribir el método frenar
    @Override
    public void frenar() {
        System.out.println("El Honda Civic frena con suavidad");
    }
}