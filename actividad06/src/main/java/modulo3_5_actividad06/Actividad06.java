package modulo3_5_actividad06;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Actividad06 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: pide el nombre y muestra el saludo.
        String nombre = JOptionPane.showInputDialog("Escribe tu nombre: ");
        System.out.println("Hola, "+ nombre);
        /////////////////////////////////////////////////
        //Segunda opción escribir en la consola
        System.out.println("Escribe tu nombre aqui tambien: ");
        String nombre_2 = input.nextLine();
        System.out.println("Hola, " + nombre_2);
        		
        
    }
}
