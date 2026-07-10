package modulo3_5_actividad06;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad06 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        String nombre = JOptionPane.showInputDialog("Escribes tu nombre: ");
        System.out.println("Hola, " + nombre);
        // TODO: pide el nombre y muestra el saludo.
    }
}
