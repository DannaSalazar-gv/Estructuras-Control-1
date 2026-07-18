/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio8;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String clave;
        
        do{
            System.out.println("Ingrese la contraseña: ");
            clave = sc.nextLine();
        } while (!clave.equals("java2026"));
        System.out.println("Acceso concedido");
    }
}
