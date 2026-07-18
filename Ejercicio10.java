/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio10;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        double promedio;
        int suma = 0;
        
        for (int i = 1; i <= 10; i++){
            System.out.println("Ingrese un numero: ");
            numero = sc.nextInt();
            
            suma = suma + numero;  
        }
        promedio = suma/10;  
        System.out.println("La suma es de: " + suma);
        System.out.println("El promedio es de: " + promedio);
    }
}
