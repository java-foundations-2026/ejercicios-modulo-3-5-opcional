package modulo3_5_actividad05;

import javax.swing.JOptionPane;

public class Actividad05 {
    public static void main(String[] args) throws Exception {
        String precio = JOptionPane.showInputDialog("Precio:");
        int total = Integer.parseInt(precio) * 2;

        JOptionPane.showMessageDialog(null, "Total: " + total);
    }
}
