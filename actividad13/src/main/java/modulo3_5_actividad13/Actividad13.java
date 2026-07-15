package modulo3_5_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee Celsius y muestra Fahrenheit.
        System.out.print("Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Fahrenheit: " + fahrenheit);
    }
}
