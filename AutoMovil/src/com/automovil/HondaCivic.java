/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author loren
 */
public class HondaCivic extends AutoMovil {
    public HondaCivic(String marca, String modelo,int anio,String color) {
       super(marca,modelo,color,anio);
       System.out.println("Constructor de HondaCivic");
    }
   
    @Override 
    public void encender(){
    System.out.println("El Honda civic se ha encendido");
    }
    @Override
    public void apagar(){
    System.out.println("El  Honda civic esta en parking");
    }

}
