package modulo3_5_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee nombre completo, edad y tres notas. Muestra la ficha.
        System.out.print("Nombre y apellidos del estudiante: ");
        String nombre = input.nextLine();
        System.out.print("Edad: ");
        int edad = input.nextInt();
        System.out.print("Nota de primera evaluación: ");
        double nota1 = input.nextDouble();
        System.out.print("Nota de segunda evaluación: ");
        double nota2 = input.nextDouble();
        System.out.print("Nota de tercera evaluación: ");
        double nota3 = input.nextDouble();
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + (nota1 + nota2 + nota3)/3);
    }
}
