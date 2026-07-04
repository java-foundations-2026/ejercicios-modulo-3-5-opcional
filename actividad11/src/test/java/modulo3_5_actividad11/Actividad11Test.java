package modulo3_5_actividad11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

public class Actividad11Test {

    @Test
    void pruebaSalidaEsperada() throws Exception {
        String salida = ejecutarMain();
        assertTrue(salida.contains("Producto: Libro"), "Falta en la salida: Producto: Libro");
        assertTrue(salida.contains("Subtotal: 30.0"), "Falta en la salida: Subtotal: 30.0");
        assertTrue(salida.contains("Impuesto: 6.3"), "Falta en la salida: Impuesto: 6.3");
        assertTrue(salida.contains("Total: 36.3"), "Falta en la salida: Total: 36.3");
    }

    private String ejecutarMain() throws Exception {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream("Libro\n3\n10.0\n".getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            Actividad11.main(new String[0]);
        } finally {
            System.setOut(originalOut);
            System.setIn(originalIn);
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
