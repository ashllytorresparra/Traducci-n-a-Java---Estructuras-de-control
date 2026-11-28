package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese su edad: ");
            int edad = sc.nextInt();
            
            if (edad >= 18) {
                System.out.println("Es mayor de edad.");
            }
        }
    }
}
