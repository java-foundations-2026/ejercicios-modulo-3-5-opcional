package modulo3_5_actividad15;

import java.util.Scanner;
import java.io.File;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        // TODO: lee datos.txt y calcula el total de cada linea y el total general.
    	
    	 Scanner input = new Scanner(new File("datos.txt"));

         double totalGeneral = 0;

         while (input.hasNextLine()) {
             String producto = input.next();
             int cantidad = input.nextInt();
             double precio = input.nextDouble();

             double total = cantidad * precio;
             totalGeneral += total;

             System.out.println(producto + ": " + total);
         }

         System.out.println("Total general: " + totalGeneral);

    }
}
