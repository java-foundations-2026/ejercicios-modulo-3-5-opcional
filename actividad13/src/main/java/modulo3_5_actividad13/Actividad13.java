package modulo3_5_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee Celsius y muestra Fahrenheit.
        System.out.println("Escribe los Grados centigrados para poder hacer la conversion en Fahrenheit ");
        String grado = input.nextLine();
        double gradoNum = Double.parseDouble(grado);
        
        double total = ((gradoNum * 1.8) + 32) ;
        
        System.out.println("Farenheit: " + total);
        
        
        
    }
}
