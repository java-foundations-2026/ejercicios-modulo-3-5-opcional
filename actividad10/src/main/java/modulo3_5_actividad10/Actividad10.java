package modulo3_5_actividad10;

import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args) throws Exception {
        String datos = "Ana libro 2 12,5"; //El 12.5 tenia un error donde a la hora de 
        Scanner input = new Scanner(datos);//leer por culpa del punto daba fallo y hay que cambiarlo por una coma

        // TODO: lee nombre, producto, cantidad y precio.
        
        //Esto hace que lea los nombres del string datos.
        String nombre = input.next();
        String producto = input.next();
        int cantidad = input.nextInt();
        double precio = input.nextDouble();
        
        //Y aqui es donde se escribiran los datos
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio: "+ precio);
        
        input.close();
        
        
    }
}
