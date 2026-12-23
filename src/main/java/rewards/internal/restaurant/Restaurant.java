package rewards.internal.restaurant;

import common.money.MonetaryAmount;
import common.money.Percentage;

import rewards.Dining;
import rewards.internal.account.Account;

/**
 * A restaurant establishment in the network. Like AppleBee's.
 *
 * <p>Restaurants calculate how much benefit may be awarded to an account for dining based on a
 * benefit percentage.
 */
public class Restaurant {

    private final String number;

    private final String name;

    private Percentage benefitPercentage;

    /**
     * Creates a new restaurant
     *
     * @param number the restaurant's merchant number
     * @param name the name of the restaurant
     */
    public Restaurant(String number, String name) {
        this.number = number;
        this.name = name;
    }

    /** Returns the merchant number of this restaurant. */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the percentage benefit to be awarded for eligible dining transactions.
     *
     * @param benefitPercentage the benefit percentage
     */
    public void setBenefitPercentage(Percentage benefitPercentage) {
        this.benefitPercentage = benefitPercentage;
    }

    /**
     * Calculate the benefit eligible to this account for dining at this restaurant.
     *
     * @param account the account that dined at this restaurant
     * @param dining a dining event that occurred
     * @return the benefit amount eligible for reward
     */
    public MonetaryAmount calculateBenefitFor(Account account, Dining dining) {
        return dining.getAmount().multiplyBy(benefitPercentage);
    }
}
