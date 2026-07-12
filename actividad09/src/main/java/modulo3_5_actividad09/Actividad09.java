package modulo3_5_actividad09;

import javax.swing.JOptionPane;

public class Actividad09 {
    public static void main(String[] args) throws Exception {
        // TODO: pide nombre y ciudad con JOptionPane y muestra un mensaje final.
    	String nombre = JOptionPane.showInputDialog("Escribe tu nombre.");
    	String ciudad = JOptionPane.showInputDialog("Donde vives.");
    	//Opcion con JOptionpane
    	JOptionPane.showMessageDialog(null, "Buenos dias "+ nombre + ", estamos en " + ciudad + 
    			".", "Saludo personalizado", 3);
    	//Opcion con mensaje en consola
    	System.out.println("Buenos dias "+ nombre + ", estamos en " + ciudad + 
    			".");
    			
    			
    }
}
