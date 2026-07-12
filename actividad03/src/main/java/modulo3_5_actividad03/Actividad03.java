package modulo3_5_actividad03;

import java.util.Scanner;

public class Actividad03 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Escribe tu edad: ");
        String edad = input.nextLine();
        int edadNum = Integer.parseInt(edad);
        int proximaEdad = edadNum + 1;

        System.out.println("Edad proximo año: " + proximaEdad);
    }
}
