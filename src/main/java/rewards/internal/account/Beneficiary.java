package rewards.internal.account;

import common.money.MonetaryAmount;
import common.money.Percentage;

/**
 * A single beneficiary allocated to an account. Each beneficiary has a name (e.g. Annabelle) and a
 * savings balance tracking how much money has been saved for he or she to date (e.g. $1000).
 */
public class Beneficiary {

    private final String name;

    private final Percentage allocationPercentage;

    private MonetaryAmount savings = MonetaryAmount.valueOf("0.00");

    /**
     * Creates a new account beneficiary.
     *
     * @param name the name of the beneficiary
     * @param allocationPercentage the beneficiary's allocation percentage within its account
     */
    public Beneficiary(String name, Percentage allocationPercentage) {
        this.name = name;
        this.allocationPercentage = allocationPercentage;
    }

    /** Returns the beneficiary name. */
    public String getName() {
        return name;
    }

    /** Returns the beneficiary's allocation percentage in this account. */
    public Percentage getAllocationPercentage() {
        return allocationPercentage;
    }

    /** Returns the amount of savings this beneficiary has accrued. */
    public MonetaryAmount getSavings() {
        return savings;
    }

    /**
     * Credit the amount to this beneficiary's saving balance.
     *
     * @param amount the amount to credit
     */
    public void credit(MonetaryAmount amount) {
        savings = savings.add(amount);
    }
}
