package modulo3_5_actividad15;

import java.util.Scanner;

public class Actividad15 {
    public static void main(String[] args){
        
    	Scanner sc = new Scanner(Actividad15.class.getResourceAsStream("datos.txt"));

    	String a1 = sc.next();
    	int cantidad1 = Integer.parseInt(sc.next());
    	double precio1 = Double.parseDouble(sc.next());
    	//String a3 = sc.nextLine();
    	String a2 = sc.next();
    	int cantidad2 = Integer.parseInt(sc.next());
    	double precio2 = Double.parseDouble(sc.next());
    	
    	System.out.println(a1 + ": " + (cantidad1 * precio1) );
    	System.out.println(a2 + ": " + (cantidad2 * precio2) );
    	
    	System.out.println("Total general: " + ((cantidad1 * precio1) + (cantidad2 * precio2)));

    	sc.close();
    }
}
