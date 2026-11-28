package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int suma = 0;
            int cantidad = 10;
            
            for (int i = 1; i <= cantidad; i++) {
                System.out.print("Ingrese el número entero " + i + ": ");
                int numero = sc.nextInt();
                suma += numero;
            }
            
            double promedio = (double) suma / cantidad;
            
            System.out.println("\nSuma: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}