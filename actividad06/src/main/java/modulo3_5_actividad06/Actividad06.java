package modulo3_5_actividad06;

import java.util.Scanner;

public class Actividad06 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: pide el nombre y muestra el saludo.
        System.out.println("Introduce tu nombre: ");
        String nombre = input.nextLine();
        
       System.out.println("Hola, " + nombre);
        
    }
}
