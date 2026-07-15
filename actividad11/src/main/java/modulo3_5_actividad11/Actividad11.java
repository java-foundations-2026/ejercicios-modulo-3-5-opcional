package modulo3_5_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee producto, cantidad y precio. Calcula subtotal, impuesto y total.

        System.out.print("Producto: ");
        String producto = input.nextLine();

        System.out.print("Cantidad: ");
        int cantidad = input.nextInt();

        System.out.print("Precio: ");
        double precio = input.nextDouble();

        double subtotal = cantidad * precio;
        double impuesto = subtotal * 0.21;
        double total = subtotal + impuesto;

        System.out.println("Producto: " + producto);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto: " + impuesto);
        System.out.println("Total: " + total);

    }
}
