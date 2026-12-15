package rewards;

/**
 * A summary of a confirmed reward transaction describing a contribution made to an account that was
 * distributed among the account's beneficiaries.
 *
 * @param confirmationNumber the unique confirmation number of the reward transaction. Can be used
 *     later to look up the transaction record.
 * @param accountContribution a summary of the account contribution that was made
 */
public record RewardConfirmation(
        String confirmationNumber, AccountContribution accountContribution) {}
