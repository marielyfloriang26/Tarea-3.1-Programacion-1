/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Mariely Florian
 */
public class Main {
    public static void main(String[] args) {
        // objeto de AutoMovil
        AutoMovil miCRV = new AutoMovil("Honda", "Blanco", "A29032", "Automatico");
        miCRV.encender();
        miCRV.apagar();
        miCRV.acelerar();
        miCRV.frenar();
        
        System.out.println("----------------------------------------------");
        HondaCivic miCivic = new HondaCivic("Honda", "Azul" , "A45632" ,"Automatico");
        miCivic.encender();
        miCivic.apagar();
        miCivic.acelerar();
        miCivic.frenar();
    }
}
