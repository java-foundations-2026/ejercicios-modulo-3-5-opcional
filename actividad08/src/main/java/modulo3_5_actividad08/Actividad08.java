package modulo3_5_actividad08;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad08 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int int1 = Integer.parseInt(JOptionPane.showInputDialog("Primero entero: "));
        int int2 = Integer.parseInt(JOptionPane.showInputDialog("Segundo entero: "));
        System.out.println("Suma: " + (int1 + int2));
        // TODO: lee dos enteros y muestra la suma.
    }
}
