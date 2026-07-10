package modulo3_5_actividad11;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        
    	String producto = JOptionPane.showInputDialog("Escribes tu producto: ");
    	int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Escribes la cantidad: "));
    	double precio = Double.parseDouble(JOptionPane.showInputDialog("Escribes el precio: "));
    	
    	double subtotal = cantidad * precio;
    	double impuesto = 6.3;
    	double total = subtotal + impuesto;
    	
    	System.out.println("Producto: " + producto);
    	System.out.println("Subtotal: " + subtotal);
    	System.out.println("Impuesto: " + impuesto);
    	System.out.println("Total: " + total);
        // TODO: lee producto, cantidad y precio. Calcula subtotal, impuesto y total.
    }
}
