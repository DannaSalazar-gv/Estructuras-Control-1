/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio5;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        double calificaciones;
        
        System.out.println("Ingrese una calificacion");
        calificaciones = sc.nextDouble();
        
        System.out.println("RESULTADOS");
        
        if(calificaciones >= 9 && calificaciones <= 10){
          System.out.print("Excelente");
          
        } 
        if(calificaciones >= 8 && calificaciones <= 9){
            System.out.println("Muy Bueno");
        }
        if(calificaciones >= 7 && calificaciones <= 8){
            System.out.println("Bueno");
        }
        if(calificaciones >= 5 && calificaciones <= 7){
            System.out.println("Regular");
        }
        if(calificaciones >= 0 && calificaciones <= 5){
            System.out.println("Deficiente");
        }
        
    }
}
