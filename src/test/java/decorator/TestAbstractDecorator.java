package decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestAbstractDecorator {

    @Test
    void testDelegation() {
        FakeSmartDocument doc = new FakeSmartDocument("gs://x", "hello");
        AbstractDecorator decorator = new AbstractDecorator(doc) {};

        assertEquals("hello", decorator.parse());
        assertEquals(1, doc.parseCalls);
    }
}
