/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio7;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        int contador = 0;
        int suma = 0;

        do{
            System.out.println("Ingrese un numero");
            numero = sc.nextInt();
            
            if (numero >= 0){
                suma = suma + numero;
                contador++;
            }
        }while (numero >= 0);
        System.out.println("RESULTADOS");
        System.out.println("La cantidad de numeros ingresada es de: " + contador);
        System.out.print("La suma total es de: " + suma);
    }
}
