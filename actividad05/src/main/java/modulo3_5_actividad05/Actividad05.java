package modulo3_5_actividad05;

import javax.swing.JOptionPane;

public class Actividad05 {
    public static void main(String[] args) throws Exception {
        String precio = JOptionPane.showInputDialog("Precio: ");
        double precioNum = Double.parseDouble(precio);
        Double total =  precioNum * 2;

        JOptionPane.showMessageDialog(null, "Total: " + total);
    }
}
