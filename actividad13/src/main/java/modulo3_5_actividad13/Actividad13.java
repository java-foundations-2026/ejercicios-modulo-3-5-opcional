package modulo3_5_actividad13;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        double Cels = Double.parseDouble(JOptionPane.showInputDialog("Escribes Celsius: "));
        double Fahrenheit = (Cels * (9/5.0)) + 32;
        
        System.out.println("Fahrenheit: " + Fahrenheit);
        // TODO: lee Celsius y muestra Fahrenheit.
    }
}
