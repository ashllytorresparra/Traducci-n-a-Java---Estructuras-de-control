package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese un número entre 1 y 7: ");
            int dia = sc.nextInt();
            
            switch (dia) {
                case 1 -> System.out.println("Lunes");
                case 2 -> System.out.println("Martes");
                case 3 -> System.out.println("Miércoles");
                case 4 -> System.out.println("Jueves");
                case 5 -> System.out.println("Viernes");
                case 6 -> System.out.println("Sábado");
                case 7 -> System.out.println("Domingo");
                default -> System.out.println("Número inválido. Debe ingresar un valor entre 1 y 7.");
            }
        }
    }
}