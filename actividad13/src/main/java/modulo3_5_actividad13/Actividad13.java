package modulo3_5_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee Celsius y muestra Fahrenheit.
        System.out.print("Grados celcius: ");
        double celcius = input.nextDouble();
        
        System.out.println("Fahrenheit: " + ((celcius * 1.8)+32));
    }
}
