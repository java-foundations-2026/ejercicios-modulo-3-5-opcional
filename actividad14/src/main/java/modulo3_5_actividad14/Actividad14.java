package modulo3_5_actividad14;

import java.util.Scanner;
import java.io.File;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        // TODO: lee el archivo datos.txt linea por linea.
    	Scanner sc = new Scanner(
    			Actividad14.class.getResourceAsStream("datos.txt"));
    	String lineaSiguiente = sc.nextLine();
    	System.out.println(lineaSiguiente);
    	
    	String lineaSiguiente2 = sc.nextLine();
    	System.out.println(lineaSiguiente2);
    	
    	String lineaSiguiente3 = sc.nextLine();
    	System.out.println(lineaSiguiente3);
    	
    	sc.close();
    }
}
