/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.matematica;

/**
 *
 * @author eitha
 */

//Nombre de la clase
public class CalculadoraMatematica {
    
    
   //Atributos de la clase
   private double numero1;
   private double numero2;
   
   
   //Constructor
    public CalculadoraMatematica() {
        this.numero1 = 0;
        this.numero2 = 0;
    }
   
  
  //Metodos para establecer numeros
    public void establecerNumeros(double numero1, double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
        
    }
    
    //Metodo para la suma
    public double suma(){
      return numero1 + numero2;
    }
    
    //Metodo para la resta
    public double resta(){
      return numero1 - numero2;
        
    }
   
    //Metodo para la multiplicacion
    public double multiplicacion(){
        return numero1 * numero2;
        
    }
    
    //Metodo para la division
    public double division(){
        if (numero2 == 0){
            
            System.out.println("Error: no se puede dividir entre cero.");
        }
        
        return numero1 / numero2;
    }
}
