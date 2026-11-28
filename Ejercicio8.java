package com.mycompany.traduccionajava;

/**
 * @author Ashlly Yamilexy Torres Parra
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String passwordCorrecta = "java2026";
            String passwordIngresada;
            
            do {
                System.out.print("Ingrese la contraseña: ");
                passwordIngresada = sc.nextLine();
                
                if (!passwordIngresada.equals(passwordCorrecta)) {
                    System.out.println("Contraseña incorrecta. Intente nuevamente.");
                }
            } while (!passwordIngresada.equals(passwordCorrecta));
            
            System.out.println("Acceso concedido.");
        }
    }
}