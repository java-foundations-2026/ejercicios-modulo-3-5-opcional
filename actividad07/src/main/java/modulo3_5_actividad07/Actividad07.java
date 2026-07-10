package modulo3_5_actividad07;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Escribes tu edad: "));
        System.out.println("Edad proximo ano: " + (edad + 1));
        // TODO: lee la edad y calcula la edad del proximo anio.
    }
}
