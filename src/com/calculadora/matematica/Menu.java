    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.matematica;

/**
 *
 * @author eitha
 */

//Importamos la libreria 'Scanner' para la entrada de datos
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      //Llamamos a la clase calculadoraMatematica
        CalculadoraMatematica calculadora = new CalculadoraMatematica();
        
        //Variable opcion, para poder utilizar el menu
        int opcion;
        
        //Abrimos el bucle do-while
        do {
            //Mostrar menu opciones
            System.out.println("=== Menu Calculadora ===");
            System.out.println("1. Ingresar numeros");
            System.out.println("2. Sumar");
            System.out.println("3. Restar");
            System.out.println("4. Multiplicar");
            System.out.println("5. Dividir");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
         
            
            
            opcion = sc.nextInt();
            
            //Estructura de control Switch, para navegar por el menu
            switch (opcion) {
                
                //caso 1: se ingresan los 2 numeros
                case 1:
                    //Se pide el primer numero
                    System.out.println("Ingrese el primer numero: ");
                    double numero1 = sc.nextDouble();
                    
                    //Se pide el segundo numero
                    System.out.println("Ingrese el segundo numero:");
                    double numero2 = sc.nextDouble();
                    calculadora.establecerNumeros(numero1, numero2);
                  
                   break;
                    
                 //Muestra el resultado de la suma
                case 2:
                    System.out.println("El resultado de la suma es: " + calculadora.suma());
                break;
                
                  //Muestra el resultado de la suma
                case 3:
                    System.out.println("El resultado de la resta es: " + calculadora.resta());
                break;
                    
                  //Muestra el resultado de la resta
                case 4: 
                    System.out.println("El resultado de la multiplicacion es: " + calculadora.multiplicacion());
                break;
                
                  //Muestra el resultado de la multiplicacion
                case 5:
                    System.out.println("El resultado de la division es: " + calculadora.division());
                    break;
                    
                      //Cierra el programa
                case 0:
                    System.out.println("Cerrando el programa...");
                   break;
                   
                     //Muestra un mensaje en caso de que no se seleccione una opcion valida
                default: 
                    System.out.println("Opcion invalida. Por favor eliga una opcion nuevamente");
                    break;
               
            }  
            //cerramos el bucle do-while
        } while (opcion != 0);
    
            sc.close();
    }
    
}
        
      
