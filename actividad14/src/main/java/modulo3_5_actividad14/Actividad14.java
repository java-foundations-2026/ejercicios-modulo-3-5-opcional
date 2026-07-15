package modulo3_5_actividad14;

import java.util.Scanner;
import java.io.File;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
    	Scanner input = new Scanner(new File("datos.txt"));
    	
        // TODO: lee el archivo datos.txt linea por linea.
    	
    	while (input.hasNextLine()) {
            System.out.println("Linea leida: " + input.nextLine());
        }

    	
    	
    }
}
