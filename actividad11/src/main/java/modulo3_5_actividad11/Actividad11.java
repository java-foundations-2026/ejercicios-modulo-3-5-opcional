package modulo3_5_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee producto, cantidad y precio. Calcula subtotal, impuesto y total.
        System.out.print("Producto: ");
        String prod = input.nextLine();
        System.out.print("Cantidad: ");
        int cant = input.nextInt();
        System.out.print("Precio: ");
        double precio = input.nextDouble();
        
        double subT = cant * precio;
        double imp = subT * 0.21;
        
        System.out.println("Producto: " + prod);
        System.out.println("Subtotal: " + subT);
        System.out.println("Impuesto: " + imp);
        System.out.println("Impuesto: " + (imp + subT));
        
    }
}
