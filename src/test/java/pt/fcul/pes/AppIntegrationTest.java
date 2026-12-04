package pt.fcul.pes;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** Teste de integração: a aplicação corre de ponta a ponta com o relógio real. */
class AppIntegrationTest {

    @Test
    void printsDescriptionsAndOverdueCount() {
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
        try {
            App.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        String output = captured.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Rever PR: termina hoje"), output);
        assertTrue(output.contains("Tarefa inexistente: Inexistente"), output);
        assertTrue(output.contains("Atrasadas: 1"), output);
    }
}
