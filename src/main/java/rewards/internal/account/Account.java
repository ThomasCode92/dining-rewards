package rewards.internal.account;

import static java.util.Collections.unmodifiableSet;
import static java.util.HashSet.newHashSet;

import common.money.MonetaryAmount;
import common.money.Percentage;
import common.repository.Entity;

import rewards.AccountContribution;
import rewards.AccountContribution.Distribution;

import java.util.HashSet;
import java.util.Set;

/**
 * An account for a member of the reward network. An account has one or more beneficiaries whose
 * allocations must add up to 100%.
 *
 * <p>An account can make contributions to its beneficiaries. Each contribution is distributed among
 * the beneficiaries based on an allocation.
 *
 * <p>An entity. An aggregate.
 */
public class Account extends Entity {

    private final String number;

    private final String name;

    private final Set<Beneficiary> beneficiaries = new HashSet<>();

    /**
     * Create a new account.
     *
     * @param number the account number
     * @param name the name of the account
     */
    public Account(String number, String name) {
        this.number = number;
        this.name = name;
    }

    /** Returns the number used to uniquely identify this account. */
    public String getNumber() {
        return number;
    }

    /**
     * Returns the beneficiaries for this account.
     *
     * <p>Callers should not attempt to hold on or modify the returned set. This method should only
     * be used transitively; for example, called to facilitate account reporting.
     *
     * @return the beneficiaries of this account
     */
    public Set<Beneficiary> getBeneficiaries() {
        return unmodifiableSet(beneficiaries);
    }

    /**
     * Add a single beneficiary with the specified allocation percentage.
     *
     * @param beneficiaryName the name of the beneficiary (should be unique)
     * @param allocationPercentage the beneficiary's allocation percentage within this account
     */
    public void addBeneficiary(String beneficiaryName, Percentage allocationPercentage) {
        beneficiaries.add(new Beneficiary(beneficiaryName, allocationPercentage));
    }

    /**
     * Used to restore an allocated beneficiary. Should only be called by the repository responsible
     * for reconstituting this account.
     *
     * @param beneficiary the beneficiary
     */
    void restoreBeneficiary(Beneficiary beneficiary) {
        beneficiaries.add(beneficiary);
    }

    /**
     * Make a monetary contribution to this account. The contribution amount is distributed among
     * the account's beneficiaries based on each beneficiary's allocation percentage.
     *
     * @param amount the total amount to contribute
     */
    public AccountContribution makeContribution(MonetaryAmount amount) {
        if (!isValid()) {
            throw new IllegalStateException(
                    "Cannot make contributions to this account: it has invalid beneficiary allocations");
        }

        var distributions = distribute(amount);
        return new AccountContribution(getNumber(), amount, distributions);
    }

    /**
     * Validation check that returns true only if the total beneficiary allocation adds up to 100%.
     */
    private boolean isValid() {
        var totalPercentage = Percentage.zero();
        for (var b : beneficiaries) {
            totalPercentage = totalPercentage.add(b.getAllocationPercentage());
        }
        return totalPercentage.equals(Percentage.oneHundred());
    }

    /**
     * Distribute the contribution amount among this account's beneficiaries.
     *
     * @param amount the total contribution amount
     * @return the individual beneficiary distributions
     */
    private Set<Distribution> distribute(MonetaryAmount amount) {
        Set<Distribution> distributions = newHashSet(beneficiaries.size());
        for (var beneficiary : beneficiaries) {
            var distributionAmount = amount.multiplyBy(beneficiary.getAllocationPercentage());
            beneficiary.credit(distributionAmount);
            distributions.add(new Distribution(
                    beneficiary.getName(),
                    distributionAmount,
                    beneficiary.getAllocationPercentage(),
                    beneficiary.getSavings()));
        }
        return distributions;
    }
}
