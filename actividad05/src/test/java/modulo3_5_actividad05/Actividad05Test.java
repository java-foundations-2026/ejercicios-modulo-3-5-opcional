package modulo3_5_actividad05;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

public class Actividad05Test {

    @Test
    void compruebaCodigoFuente() throws Exception {
        String source = Files.readString(
                Path.of("src/main/java/modulo3_5_actividad05/Actividad05.java"),
                StandardCharsets.UTF_8);
        assertTrue(source.contains("JOptionPane.showInputDialog"), "Debes pedir el dato con JOptionPane.showInputDialog.");
        assertTrue(source.contains("JOptionPane.showMessageDialog"), "Debes mostrar el resultado con JOptionPane.showMessageDialog.");
        assertTrue(source.contains("Double.parseDouble") || source.contains("Integer.parseInt"), "Debes convertir el texto antes de operar.");
    }

    private int count(String source, String text) {
        int matches = 0;
        int index = source.indexOf(text);
        while (index >= 0) {
            matches++;
            index = source.indexOf(text, index + text.length());
        }
        return matches;
    }
}
