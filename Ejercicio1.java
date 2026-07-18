/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;
import java.util.Scanner;
/**
 *
 * @author Danna Salazar
 */
public class Ejercicio1 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       String nombre;
       int edad;
       String carrera;
       double estatura;
       
       System. out.println("Ingrese su nombre");
       nombre = sc.next();
       
       System.out.println("Ingrese su edad");
       edad = sc.nextInt();
       
       sc.nextLine();
       
       System.out.println("Ingrese su carrera");
       carrera = sc.nextLine();
       
       System.out.println("Ingrese su estatura");
       estatura = sc.nextDouble();
       
       System.out.println("Datos registrados");
       System.out.println("Su nombre es: " + nombre);
       System.out.println("Su edad es: " + edad);
       System.out.println("Su carrera es:" + carrera);
       System.out.println("su estatura es: " + estatura);
       
    }
}
