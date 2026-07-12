package modulo3_5_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // TODO: lee nombre completo, edad y tres notas. Muestra la ficha.
        System.out.println("Cual es tu nombre: ");
        String nombreCompleto = input.nextLine();
        
        System.out.println("Cual es tu edad: ");
        String edad = input.nextLine();
        
        System.out.println("Escribe la primera nota.");  //estos tres apartados lo que hace es que el numero que ponga el 
        String nota1Text = input.nextLine(); // en texto luego se cambie el dato a double
        Double nota1Num = Double.parseDouble(nota1Text);
        
        System.out.println("Escribe la segunda nota.");
        String nota2Text = input.nextLine();
        Double nota2Num = Double.parseDouble(nota2Text);
        
        System.out.println("Escribe la tercera nota.");
        String nota3Text = input.nextLine();
        Double nota3Num = Double.parseDouble(nota3Text);
        
        System.out.println("Promedio: "+ ((nota1Num + nota2Num + nota3Num)/3));

    }
}
