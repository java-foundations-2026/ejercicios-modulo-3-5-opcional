package modulo3_5_actividad08;

import java.util.Scanner;

public class Actividad08 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee dos enteros y muestra la suma.
        System.out.println("Calculadora de sumas");
        System.out.println("Escribe el primer numero");
        String num1Text = input.nextLine();
        double num1 = Double.parseDouble(num1Text);
        
        System.out.println("Escribe el segundo numero");
        String num2Text = input.nextLine();
        double num2 = Double.parseDouble(num2Text);
        
        double total = num1 + num2;
        System.out.println("Total: "+ num1+ " + " + num2+ " = " + total);

    }
}
