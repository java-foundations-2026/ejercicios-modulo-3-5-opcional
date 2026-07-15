package modulo3_5_actividad08;

import java.util.Scanner;

public class Actividad08 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee dos enteros y muestra la suma.
        System.out.println("Introduce el primer número: ");
        int num1 = input.nextInt();
        
        System.out.println("Introduce el segundo número: ");
        int num2 = input.nextInt();
        
        int suma = num1 + num2;
        
        System.out.println("Suma: " + suma);
    }
}
