package common.money;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/** Unit tests that make sure the MonetaryAmount class works in isolation. */
class MonetaryAmountTest {

    @Nested
    class ValueOf {

        @Test
        void shouldCreateMonetaryAmountFromString() {
            var amount = MonetaryAmount.valueOf("100");
            assertEquals("$100.00", amount.toString());
        }

        @Test
        void shouldCreateMonetaryAmountFromStringWithDollarSign() {
            var amount = MonetaryAmount.valueOf("$100");
            assertEquals("$100.00", amount.toString());
        }

        @Test
        void shouldThrowExceptionForEmptyString() {
            assertThrows(IllegalArgumentException.class, () -> MonetaryAmount.valueOf(""));
        }

        @Test
        void shouldThrowExceptionForNullString() {
            assertThrows(IllegalArgumentException.class, () -> MonetaryAmount.valueOf(null));
        }
    }

    @Nested
    class Add {

        @Test
        void shouldAddTwoMonetaryAmounts() {
            var amount1 = MonetaryAmount.valueOf("100.00");
            var amount2 = MonetaryAmount.valueOf("100.00");
            assertEquals(MonetaryAmount.valueOf("200.00"), amount1.add(amount2));
            assertEquals("$200.00", amount1.add(amount2).toString());
        }
    }

    @Nested
    class Multiply {

        @Test
        void shouldMultiplyMonetaryAmountByPercentage() {
            var amount = MonetaryAmount.valueOf("100.0");
            assertEquals(
                    MonetaryAmount.valueOf("8.00"), amount.multiplyBy(Percentage.valueOf("8%")));
        }
    }
}
