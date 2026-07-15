package modulo3_5_actividad04;

import java.util.Scanner;

public class Actividad04 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int edad = input.nextInt();
        input.nextLine();
        String nombre = input.nextLine();
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
