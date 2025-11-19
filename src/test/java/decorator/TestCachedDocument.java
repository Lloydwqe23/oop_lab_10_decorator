package decorator;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestCachedDocument {

    @BeforeEach
    void cleanDb() {
        File db = new File("cache.db");
        if (db.exists()) db.delete();
    }

    @Test
    void testCacheStoresAndReturnsValues() {
        FakeSmartDocument fake = new FakeSmartDocument("gs://test/image", "OCR_RESULT");
        CachedDocument cached = new CachedDocument(fake);

        String first = cached.parse();
        assertEquals("OCR_RESULT", first);
        assertEquals(1, fake.parseCalls);

        String second = cached.parse();
        assertEquals("OCR_RESULT", second);
        assertEquals(1, fake.parseCalls, "SmartDocument should NOT be called on cache hit");
    }

    @Test
    void testCacheMissThenHit() {
        FakeSmartDocument fake = new FakeSmartDocument("gs://abc", "TEXT123");
        CachedDocument cached = new CachedDocument(fake);

        cached.parse();
        assertEquals(1, fake.parseCalls);

        cached.parse();
        assertEquals(1, fake.parseCalls, "Should NOT call SmartDocument again");
    }
}
