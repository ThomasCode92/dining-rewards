package rewards.internal.reward;

import static common.datetime.SimpleDate.today;

import rewards.AccountContribution;
import rewards.Dining;
import rewards.RewardConfirmation;

import java.sql.Date;
import java.sql.SQLException;

import javax.sql.DataSource;

/**
 * JDBC implementation of a reward repository that records the result of a reward transaction by
 * inserting a reward confirmation record.
 */
public class JdbcRewardRepository implements RewardRepository {

    private DataSource dataSource;

    private static final String INSERT_CONFIRMATION_SQL = """
            INSERT INTO reward (confirmation_number, reward_amount, reward_date, account_number, dining_merchant_number, dining_date, dining_amount)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

    private static final String CONFIRMATION_NUMBER_SQL =
            "SELECT NEXTVAL('reward_confirmation_number_seq')";

    /**
     * Sets the data source this repository will use to insert rewards.
     *
     * @param dataSource the data source
     */
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public RewardConfirmation confirmReward(AccountContribution contribution, Dining dining) {
        try (var connection = dataSource.getConnection();
                var ps = connection.prepareStatement(INSERT_CONFIRMATION_SQL)) {
            var confirmationNumber = nextConfirmationNumber();

            ps.setString(1, confirmationNumber);
            ps.setBigDecimal(2, contribution.amount().asBigDecimal());
            ps.setDate(3, Date.valueOf(today().asLocalDate()));
            ps.setString(4, contribution.accountNumber());
            ps.setString(5, dining.getMerchantNumber());
            ps.setDate(6, Date.valueOf(dining.getDate().asLocalDate()));
            ps.setBigDecimal(7, dining.getAmount().asBigDecimal());
            ps.execute();

            return new RewardConfirmation(confirmationNumber, contribution);
        } catch (SQLException e) {
            throw new RuntimeException("SQL exception occurred inserting reward record", e);
        }
    }

    /**
     * Retrieves the next confirmation number from the sequence.
     *
     * @return the next confirmation number
     */
    private String nextConfirmationNumber() {
        try (var conn = dataSource.getConnection();
                var ps = conn.prepareStatement(CONFIRMATION_NUMBER_SQL);
                var rs = ps.executeQuery()) {
            rs.next();
            return rs.getString(1);
        } catch (SQLException e) {
            throw new RuntimeException("SQL exception getting next confirmation number", e);
        }
    }
}
