package common.datetime;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

/**
 * Unit tests for the "Simple Date" wrapper around a LocalDate that tracks month/date/year only,
 * with no provision for tracking time.
 */
public class SimpleDateTest {

    @Test
    void testToday() throws ReflectiveOperationException {
        var today = SimpleDate.today();
        assertEquals(unwrap(today), LocalDate.now());
    }

    /** Extract the base LocalDate field from a SimpleDate using the reflection API. */
    private LocalDate unwrap(SimpleDate simpleDate) throws ReflectiveOperationException {
        var field = SimpleDate.class.getDeclaredField("base");
        field.setAccessible(true);
        return (LocalDate) field.get(simpleDate);
    }
}
