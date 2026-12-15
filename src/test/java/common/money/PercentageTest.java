package common.money;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

/** Unit tests that make sure the Percentage class works in isolation. */
class PercentageTest {

    @Nested
    class Constructor {

        @Test
        void shouldCreateNewPercentage() {
            var percentage = new Percentage(new BigDecimal(".25"));
            assertEquals("25%", percentage.toString());
        }

        @Test
        void shouldCreateNewPercentageWithRounding() {
            var percentage = new Percentage(new BigDecimal(".255555"));
            assertEquals("26%", percentage.toString());
        }

        @Test
        void shouldThrowExceptionForValueGreaterThanOne() {
            var value = new BigDecimal("1.01");
            assertThrows(IllegalArgumentException.class, () -> new Percentage(value));
        }

        @Test
        void shouldThrowExceptionForValueLessThanZero() {
            var value = new BigDecimal("-0.01");
            assertThrows(IllegalArgumentException.class, () -> new Percentage(value));
        }
    }

    @Nested
    class ValueOf {

        @Test
        void shouldCreatePercentageFromString() {
            var percentage = Percentage.valueOf("100%");
            assertEquals("100%", percentage.toString());
        }

        @Test
        void shouldComparePercentageValues() {
            assertEquals(Percentage.valueOf("0.01"), Percentage.valueOf("1%"));
        }

        @Test
        void shouldCreateEqualPercentages() {
            var percentage1 = Percentage.valueOf("25%");
            var percentage2 = Percentage.valueOf("25%");
            assertEquals(percentage1, percentage2);
        }

        @Test
        void shouldThrowExceptionForEmptyString() {
            assertThrows(IllegalArgumentException.class, () -> Percentage.valueOf(""));
        }

        @Test
        void shouldThrowExceptionForNullString() {
            assertThrows(IllegalArgumentException.class, () -> Percentage.valueOf(null));
        }
    }
}
