package rewards.internal.account;

import common.money.MonetaryAmount;
import common.money.Percentage;

import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

/** Loads accounts from a data source using the JDBC API. */
public class JdbcAccountRepository implements AccountRepository {

    private DataSource dataSource;

    private static final String FIND_BY_CREDIT_CARD_SQL = """
            SELECT a.id AS id, a.number AS account_number, a.name AS account_name,
                   c.number AS credit_card_number,
                   b.name AS beneficiary_name, b.allocation_percentage AS beneficiary_allocation_percentage, b.savings AS beneficiary_savings
            FROM account a
            JOIN account_credit_card c on c.account_id = a.id
            LEFT OUTER JOIN account_beneficiary b on b.account_id = a.id
            WHERE c.number = ?
        """;

    private static final String UPDATE_BENEFICIARY_SQL = """
            UPDATE account_beneficiary SET savings = ?
            WHERE account_id = ? AND name = ?
        """;

    /**
     * Sets the data source this repository will use to load accounts.
     *
     * @param dataSource the data source
     */
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Account findByCreditCard(String creditCardNumber) {
        try (var conn = dataSource.getConnection();
                var ps = conn.prepareStatement(FIND_BY_CREDIT_CARD_SQL)) {
            ps.setString(1, creditCardNumber);

            try (var rs = ps.executeQuery()) {
                return mapAccount(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("SQL exception occurred finding by credit card number", e);
        }
    }

    /**
     * Map the rows returned from the join of ACCOUNT and ACCOUNT_BENEFICIARY to a
     * fully-reconstituted Account aggregate.
     *
     * @param rs the set of rows returned from the query
     * @return the mapped Account aggregate
     * @throws EmptyResultDataAccessException if the result set contains no rows
     */
    private Account mapAccount(ResultSet rs) throws SQLException {
        if (!rs.next()) {
            throw new EmptyResultDataAccessException(1);
        }

        var id = rs.getLong("id");
        var number = rs.getString("account_number");
        var name = rs.getString("account_name");

        var account = new Account(number, name);
        account.setEntityId(id);

        do {
            account.restoreBeneficiary(mapBeneficiary(rs));
        } while (rs.next());

        return account;
    }

    /**
     * Maps the beneficiary columns in a single row to an AllocatedBeneficiary object.
     *
     * @param rs the result set with its cursor positioned at the current row
     * @return an allocated beneficiary
     * @throws SQLException an exception occurred extracting data from the result set
     */
    private Beneficiary mapBeneficiary(ResultSet rs) throws SQLException {
        var name = rs.getString("beneficiary_name");
        var savings = MonetaryAmount.valueOf(rs.getString("beneficiary_savings"));
        var allocationPercentage =
                Percentage.valueOf(rs.getString("beneficiary_allocation_percentage"));
        return new Beneficiary(name, allocationPercentage, savings);
    }

    @Override
    public void updateBeneficiaries(Account account) {
        try (var conn = dataSource.getConnection();
                var ps = conn.prepareStatement(UPDATE_BENEFICIARY_SQL)) {
            for (var beneficiary : account.getBeneficiaries()) {
                ps.setBigDecimal(1, beneficiary.getSavings().asBigDecimal());
                ps.setLong(2, account.getEntityId());
                ps.setString(3, beneficiary.getName());
                ps.executeBatch();
            }
        } catch (SQLException e) {
            throw new RuntimeException("SQL exception occurred updating beneficiary savings", e);
        }
    }
}
