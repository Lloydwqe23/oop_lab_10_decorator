package decorator;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class TestTimedDocument {

    @Test
    void testTimedDocumentCallsWrapped() {
        FakeSmartDocument fake = new FakeSmartDocument("gs://a", "AAA");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        TimedDocument timed = new TimedDocument(fake);
        String result = timed.parse();

        assertEquals("AAA", result);
        assertEquals(1, fake.parseCalls);
        assertTrue(out.toString().contains("Parsing took"));
    }
}
