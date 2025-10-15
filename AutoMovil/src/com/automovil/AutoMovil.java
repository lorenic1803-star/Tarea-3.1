/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author loren
 */
public class AutoMovil {
   private String marca; 
   private String modelo;
   private String color;
   private int anio;
   
   
   public AutoMovil(String marca, String modelo, String color, int anio) {
       this.marca = marca;
       this.modelo = modelo;
       this.anio=anio;
       this.color =  color;
       System.out.println("Constructor de AutoMovil");
   }  

  public String getMarca(){
  return marca;
  } 
  public void setMarca(String marca){
  this.marca=marca;
  }
  public String getModelo(){
  return modelo;
  } 
  public void setModelo(String modelo){
  this.modelo=modelo;
  }
  public String getColor(){
  return color;
  } 
  public void setColor(String color){
  this.color=color;
  }
  public int getAnio(){
  return anio;
  } 
  public void setAnio(int anio){
  this.anio=anio;
  }
  
public void encender(){
    System.out.println("El "+ modelo + "del "+ anio+ " puede arrancar");
}
public void apagar(){
    System.out.println("El "+ modelo + "del "+ anio+ " esta en parking");
}
public void frenar(){
    System.out.println("Usted piso el freno, del  " + modelo + " por lo tanto se encuentra detenido");
}   
public void info(){
    System.out.println("El " + marca + modelo + " del anio " + anio + " tiene un muy bonito color " + color);
}
   
}
