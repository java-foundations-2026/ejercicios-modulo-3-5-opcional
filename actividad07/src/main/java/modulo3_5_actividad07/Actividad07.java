package modulo3_5_actividad07;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee la edad y calcula la edad del proximo anio.
        System.out.println("Escribe tu edad: ");
        String edad = input.nextLine();
        int edadNum = Integer.parseInt(edad);
        System.out.println("El proximo año tendras: " + (edadNum + 1));
    }
}
