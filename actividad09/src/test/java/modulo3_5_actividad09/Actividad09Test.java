package modulo3_5_actividad09;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

public class Actividad09Test {

    @Test
    void compruebaCodigoFuente() throws Exception {
        String source = Files.readString(
                Path.of("src/main/java/modulo3_5_actividad09/Actividad09.java"),
                StandardCharsets.UTF_8);
        assertTrue(source.contains("JOptionPane.showInputDialog"), "Debes pedir datos con JOptionPane.showInputDialog.");
        assertTrue(count(source, "JOptionPane.showInputDialog") >= 2, "Debes pedir nombre y ciudad por separado.");
        assertTrue(source.contains("JOptionPane.showMessageDialog"), "Debes mostrar el mensaje final con JOptionPane.showMessageDialog.");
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
