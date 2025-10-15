/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author loren
 */
public class Main {
    public static void main(String[] args) {
        HondaCivic elHonda= new HondaCivic("Honda","Civic Sedan",2026,"Rojo");
        elHonda.info();
        elHonda.encender();
        elHonda.frenar();
        elHonda.apagar();
    }
    
}
