package modulo3_5_actividad14;

import java.util.Scanner;
import java.io.File;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        // TODO: lee el archivo datos.txt linea por linea.
    	Scanner sc = new Scanner(new File("datos.txt"));
    	System.out.println("Linea leida: " + sc.nextLine());
    	System.out.println("Linea leida: " + sc.nextLine());
    	System.out.println("Linea leida: " + sc.nextLine());
    }
}
