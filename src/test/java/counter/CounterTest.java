package counter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CounterTest {
    private Counter c1;
    private Counter c2;
    private Counter c3;
    private int totalBeforeSetUp;

    @BeforeEach
    void setUp() {
        totalBeforeSetUp = Counter.getTotalCreated();
        c1 = new Counter();
        c2 = new Counter();
        c3 = new Counter();
    }

    @Test
    void newCounterStartsAtZero() {
        assertEquals(0, c1.getCount());
    }

    @Test
    void incrementIncreasesCountByOne() {
        c1.increment();

        assertEquals(1, c1.getCount());
    }

    @Test
    void incrementOnlyChangesThatCounter() {
        c1.increment();
        c1.increment();
        c1.increment();
        c2.increment();

        assertEquals(3, c1.getCount());
        assertEquals(1, c2.getCount());
        assertEquals(0, c3.getCount());
    }

    @Test
    void totalCreatedIncreasesByNumberCreated() {
        assertEquals(totalBeforeSetUp + 3, Counter.getTotalCreated());
    }

    @Test
    void incrementBySucceeds() {
        assertTrue(c1.incrementBy(5));
        assertEquals(5, c1.getCount());
    }

    @Test
    void incrementByFails() {
        c1.incrementBy(2);

        assertFalse(c1.incrementBy(-3));
        assertEquals(2, c1.getCount());
    }

    @Test
    void statusReturnsSummary() {
        c1.increment();
        c1.increment();

        assertEquals("Count: 2, Total Created: " + (totalBeforeSetUp + 3), c1.status());
    }
}