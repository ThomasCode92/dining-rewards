package common.money;

import static java.math.RoundingMode.HALF_EVEN;

import java.math.BigDecimal;

/**
 * A representation of money.
 *
 * <p>A value object. Immutable.
 */
public class MonetaryAmount {

    private BigDecimal value;

    /**
     * Create a new monetary amount from the specified value.
     *
     * @param value the value of the amount; for example, in $USD "10.00" would be ten dollars,
     *     ".29" would be 29 cents
     */
    public MonetaryAmount(BigDecimal value) {
        initValue(value);
    }

    private void initValue(BigDecimal value) {
        this.value = value.setScale(2, HALF_EVEN);
    }

    /**
     * Convert the string representation of a monetary amount (e.g., $5 or 5) to a MonetaryAmount
     * object.
     *
     * @param string the monetary amount string
     * @return the monetary amount object
     */
    public static MonetaryAmount valueOf(String string) {
        if (string == null || string.isEmpty()) {
            throw new IllegalArgumentException("The monetary amount value is required");
        }
        if (string.startsWith("$")) {
            int index = string.indexOf('$');
            string = string.substring(index + 1);
        }
        var value = new BigDecimal(string);
        return new MonetaryAmount(value);
    }

    /**
     * Add to this monetary amount, returning the sum as a new monetary amount.
     *
     * @param amount the amount to add
     * @return the sum
     */
    public MonetaryAmount add(MonetaryAmount amount) {
        return new MonetaryAmount(value.add(amount.value));
    }

    /**
     * Multiply this monetary amount by a percentage.
     *
     * @param percentage the percentage
     * @return the percentage amount
     */
    public MonetaryAmount multiplyBy(Percentage percentage) {
        return new MonetaryAmount(value.multiply(percentage.asBigDecimal()));
    }

    /**
     * Get this amount as a big decimal. Useful for when a BigDecimal type is needed by an external
     * API or system.
     *
     * @return this amount as a big decimal
     */
    public BigDecimal asBigDecimal() {
        return value;
    }

    @Override
    public String toString() {
        return "$" + value.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof MonetaryAmount other) {
            return value.equals(other.value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
