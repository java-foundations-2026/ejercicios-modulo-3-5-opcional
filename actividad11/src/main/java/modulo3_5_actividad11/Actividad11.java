package modulo3_5_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee producto, cantidad y precio. Calcula subtotal, impuesto y total.
        System.out.println("Escriba un producto.");
        String producto = input.nextLine();
        
        System.out.println("Escriba la cantidad.");
        String cantidad = input.nextLine();
        
        System.out.println("Escriba el precio.");
        String precio = input.nextLine();
        
        int cantidadNum = Integer.parseInt(cantidad);
        double precioNum = Double.parseDouble(precio);
        double impuesto = 6.3;
        double subtotal = cantidadNum * precioNum;
        double total = subtotal+ impuesto;
        System.out.println("Producto: " + producto);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto: " + impuesto);
        System.out.println("Total: " + total);
        
        input.close();
    }
}
