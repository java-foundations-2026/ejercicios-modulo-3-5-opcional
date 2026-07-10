package modulo3_5_actividad14;

import java.util.Scanner;
import java.io.File;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(Actividad14.class.getResourceAsStream("datos.txt"));  
    	
    	System.out.println("Linea leida: " + sc.nextLine());
    	System.out.println("Linea leida: " + sc.nextLine());
    	System.out.println("Linea leida: " + sc.nextLine());
        // TODO: lee el archivo datos.txt linea por linea.
    	sc.close();
    }
}
