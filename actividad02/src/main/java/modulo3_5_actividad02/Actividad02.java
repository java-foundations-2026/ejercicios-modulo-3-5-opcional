package modulo3_5_actividad02;

import java.util.Scanner;

public class Actividad02 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Escribe tu nombre:");
        String nombre = input.nextLine();

        System.out.println("Hola, " + nombre);
    }
}
