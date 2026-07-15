package modulo3_5_actividad10;

import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args) throws Exception {
        String datos = "Ana libro 2 12.5";
        Scanner input = new Scanner(datos);

        // TODO: lee nombre, producto, cantidad y precio.
        String nombre = input.next();
        String producto = input.next();
        int cantidad = Integer.parseInt(input.next());
        double precio = Double.parseDouble(input.next());

        System.out.println("Nombre: " + nombre);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio: " + precio);
    }
}
