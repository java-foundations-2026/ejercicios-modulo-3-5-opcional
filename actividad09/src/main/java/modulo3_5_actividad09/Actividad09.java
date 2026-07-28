package modulo3_5_actividad09;

import javax.swing.JOptionPane;

public class Actividad09 {
    public static void main(String[] args) throws Exception {
        // TODO: pide nombre y ciudad con JOptionPane y muestra un mensaje final.
    	 String nombre = JOptionPane.showInputDialog("Nombre:");
    	 String ciudad = JOptionPane.showInputDialog("Ciudad:");
    	 JOptionPane.showMessageDialog(null, nombre + " vive en " + ciudad);
    }
}
