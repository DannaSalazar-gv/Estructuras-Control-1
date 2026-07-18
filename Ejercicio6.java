/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio6;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int opcion;
        
        System.out.println("Ingrese un numero del 1 al 7");
        opcion = sc.nextInt();
        
        switch(opcion){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domigo");
                break;
            default:
                System.out.println("Opcion Invalida");
                  
        }
    }
}
