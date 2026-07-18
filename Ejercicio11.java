/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio11;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        int mayor = 0;
        int menor = 0;
        
        for(int i =1; i <= 10; i++){
          System.out.println("Ingrese un numero:");
          numero = sc.nextInt();
          
          if(i==1){
              mayor = numero;
              menor = numero;
          } 
          if(numero>mayor){
              mayor = numero;
          }
          if( numero<menor){
              menor = numero;
          }
          }
        System.out.println("Resultados");
        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);          
    }
}
