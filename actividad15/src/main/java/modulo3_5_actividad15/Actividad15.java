package modulo3_5_actividad15;

import java.util.Scanner;
import java.io.File;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        // TODO: lee datos.txt y calcula el total de cada linea y el total general.
    	Scanner sc = new Scanner(new File("datos.txt"));
    	String prod = sc.next();
    	double cant = sc.nextDouble()+sc.nextDouble();
    	System.out.println(prod + " : " + cant);
    	String prod2 = sc.next();
    	double cant2 = sc.nextDouble()+sc.nextDouble();
    	System.out.println(prod2 + " : " + cant2);
    	System.out.println("Total general: " + (cant2 + cant));
    }
}
