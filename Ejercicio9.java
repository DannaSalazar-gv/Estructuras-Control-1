/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio9;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        
        System.out.println("Ingrese un numero: ");
        numero = sc.nextInt();
        
        for(int i = 1; i <= 12; i++){
            System.out.println(numero + "x" + i + "="+ numero * i);    
        }
    }
}
