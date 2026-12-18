package common.datetime;

import static java.time.LocalDate.now;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * A simple wrapper around a calendar for working with dates like 12/29/1977. Does not consider
 * time.
 */
public class SimpleDate {

    private final LocalDate base;

    /** Create a new simple date. */
    private SimpleDate(LocalDate date) {
        this.base = date;
    }

    /** Returns today's date. A convenient static factory method. */
    public static SimpleDate today() {
        return new SimpleDate(now(ZoneId.systemDefault()));
    }

    /** Returns the underlying LocalDate representation of this simple date. */
    public LocalDate asLocalDate() {
        return base;
    }
}
