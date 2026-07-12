package modulo3_5_actividad15;

import java.util.Scanner;
import java.io.File;
import java.security.DrbgParameters.NextBytes;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        // TODO: lee datos.txt y calcula el total de cada linea y el total general.
    	Scanner sc = new Scanner(
    			Actividad15.class.getResourceAsStream("datos.txt"));
    	String producto1 = sc.next();
    	String precio1 = sc.next();
    	double precio1Num = Double.parseDouble(precio1);
    	System.out.println(producto1 +" "+ precio1);
    	
    	String producto2 = sc.next();
    	String precio2 = sc.next();
    	double precio2Num = Double.parseDouble(precio2);
    	System.out.println(producto2 +" "+ precio2);
    	
    	Scanner input1 = new Scanner(System.in);
    	System.out.println("Escriba cantidad de lapiz:");
    	String cantidad1 = input1.nextLine();
    	int cantidad1Num = Integer.parseInt(cantidad1);
    	
    	Scanner input2 = new Scanner(System.in);
    	System.out.println("Escriba cantidad de cuaderno:");
    	String cantidad2 = input2.nextLine();
    	int cantidad2Num = Integer.parseInt(cantidad2);
    	
    	
    	double total = (precio1Num * cantidad1Num) + (precio2Num*cantidad2Num);
    	System.out.println("Total general: " + total);
    	
    	
    	
    	sc.close();
    	
    }
}
