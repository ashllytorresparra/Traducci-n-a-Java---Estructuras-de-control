package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int contador = 0;
            double sumaTotal = 0;
            
            System.out.print("Ingrese un número positivo (negativo para terminar): ");
            double numero = sc.nextDouble();
            
            while (numero >= 0) {
                contador++;
                sumaTotal += numero;
                
                System.out.print("Ingrese otro número positivo (negativo para terminar): ");
                numero = sc.nextDouble();
            }
            
            System.out.println("\nCantidad de números ingresados: " + contador);
            System.out.println("Suma total: " + sumaTotal);
        }
    }
}