package modulo3_5_actividad03;

import java.util.Scanner;

public class Actividad03 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int edad = Integer.parseInt(input.nextLine());
        int proximaEdad = edad + 1;

        System.out.println("Edad proximo ano: " + proximaEdad);
    }
}
