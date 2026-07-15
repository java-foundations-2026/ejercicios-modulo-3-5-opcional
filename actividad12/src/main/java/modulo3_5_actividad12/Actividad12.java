package modulo3_5_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee nombre completo, edad y tres notas. Muestra la ficha.

        System.out.print("Nombre completo: ");
        String nombre = input.nextLine();

        System.out.print("Edad: ");
        int edad = input.nextInt();

        System.out.print("Nota 1: ");
        double nota1 = input.nextDouble();

        System.out.print("Nota 2: ");
        double nota2 = input.nextDouble();

        System.out.print("Nota 3: ");
        double nota3 = input.nextDouble();

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
    }
}
