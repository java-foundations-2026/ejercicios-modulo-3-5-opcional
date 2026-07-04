package modulo3_5_actividad15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

public class Actividad15Test {

    @Test
    void pruebaSalidaEsperada() throws Exception {
        Files.writeString(Path.of("datos.txt"), "lapiz 3 1.5\ncuaderno 2 2.0\n", StandardCharsets.UTF_8);
        String salida = ejecutarMain();
        assertEquals("lapiz: 4.5\ncuaderno: 4.0\nTotal general: 8.5", salida.trim());
    }

    private String ejecutarMain() throws Exception {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            Actividad15.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
