package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el número 1: ");
            double numero = sc.nextDouble();
            double mayor = numero;
            double menor = numero;
            
            for (int i = 2; i <= 10; i++) {
                System.out.print("Ingrese el número " + i + ": ");
                numero = sc.nextDouble();
                
                if (numero > mayor) {
                    mayor = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
            
            System.out.println("\nNúmero mayor: " + mayor);
            System.out.println("Número menor: " + menor);
        }
    }
}