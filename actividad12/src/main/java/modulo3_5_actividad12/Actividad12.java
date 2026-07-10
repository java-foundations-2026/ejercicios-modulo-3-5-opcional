package modulo3_5_actividad12;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        String nombre = JOptionPane.showInputDialog("Escribes tu nombre: ");
    	int edad = Integer.parseInt(JOptionPane.showInputDialog("Escribes tu edad: "));
    	double nota1 = Double.parseDouble(JOptionPane.showInputDialog("Escribes la primera nota: "));
    	double nota2 = Double.parseDouble(JOptionPane.showInputDialog("Escribes la segunda nota: "));
    	double nota3 = Double.parseDouble(JOptionPane.showInputDialog("Escribes la tercera nota: "));

    	double promedio = (nota1 + nota2 + nota3) / 3;
    	
    	System.out.println("Nombre: " + nombre);
    	System.out.println("Edad: " + edad);
    	System.out.println("Promedio: " + promedio);
    	
        // TODO: lee nombre completo, edad y tres notas. Muestra la ficha.
    }
}
