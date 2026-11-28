package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese la nota del estudiante: ");
            double nota = sc.nextDouble();
            
            if (nota >= 7) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }
    }
}