/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio2 {

    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        
        int num1, num2;
        int suma, resta, multiplicacion;
        int residuo;
        double division;
        
        System.out.println("Ingrese un numero");
        num1 = sc.nextInt();
        
        System.out.println("Ingrese un numero");
        num2 = sc.nextInt();
        
        suma = num1 + num2;
        resta = num1 - num2;
        multiplicacion = num1 * num2;
        division = (double) num1/num2;
        residuo = num1 % num2;
        
        System.out.println("RESULTADOS");
        System.out.println("La suma es: " + suma);
        System.out.println("la resta es: " + resta);
        System.out.println("La multiplicacion es: " + multiplicacion);
        System.out.println("La division es: " + division);
        System.out.println("El residuo es: " + residuo);

                
    }
}
