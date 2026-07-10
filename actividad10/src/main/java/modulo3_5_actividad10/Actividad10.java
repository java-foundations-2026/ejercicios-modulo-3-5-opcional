package modulo3_5_actividad10;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad10 {
    public static void main(String[] args) throws Exception {
        String datos = "Ana libro 2 12.5";
        Scanner input = new Scanner(datos);

    	String nombre = JOptionPane.showInputDialog("Escribes tu nombre: ");
    	String producto = JOptionPane.showInputDialog("Escribes tu producto: ");
    	int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Escribes la cantidad: "));
    	double precio = Double.parseDouble(JOptionPane.showInputDialog("Escribes el precio: "));
        // TODO: lee nombre, producto, cantidad y precio.
    	
    	System.out.println("Nombre: " + nombre);
    	System.out.println("Producto: " + producto);
    	System.out.println("Cantidad: " + cantidad);
    	System.out.println("Precio: " + precio);
    }
}
