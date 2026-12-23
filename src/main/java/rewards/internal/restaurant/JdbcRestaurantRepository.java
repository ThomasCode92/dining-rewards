package rewards.internal.restaurant;

import common.money.Percentage;

import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

/** Loads restaurants from a data source using the JDBC API. */
public class JdbcRestaurantRepository implements RestaurantRepository {

    private DataSource dataSource;

    private static final String FIND_BY_MERCHANT_NUMBER_SQL = """
            SELECT merchant_number, name, benefit_percentage
            FROM restaurant
            WHERE merchant_number = ?
        """;

    /**
     * Sets the data source this repository will use to load restaurants.
     *
     * @param dataSource the data source
     */
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Restaurant findByMerchantNumber(String merchantNumber) {

        try (var conn = dataSource.getConnection();
                var ps = conn.prepareStatement(FIND_BY_MERCHANT_NUMBER_SQL)) {
            ps.setString(1, merchantNumber);

            try (var rs = ps.executeQuery()) {
                return mapRestaurant(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("SQL exception occurred finding by merchant number", e);
        }
    }

    /**
     * Maps a row returned from a query of RESTAURANT to a Restaurant object.
     *
     * @param rs the result set with its cursor positioned at the current row
     */
    private Restaurant mapRestaurant(ResultSet rs) throws SQLException {
        advanceToNextRow(rs); // go to the first row of the result set

        var name = rs.getString("name");
        var number = rs.getString("merchant_number");
        var benefitPercentage = Percentage.valueOf(rs.getString("benefit_percentage"));

        return mapRestaurant(name, number, benefitPercentage);
    }

    /**
     * Advances a ResultSet to the next row and throws an exception if there are no rows.
     *
     * @param rs the ResultSet to advance
     * @throws EmptyResultDataAccessException if there is no next row
     */
    private void advanceToNextRow(ResultSet rs) throws SQLException {
        if (!rs.next()) {
            throw new EmptyResultDataAccessException(1);
        }
    }

    /**
     * Maps the given restaurant details to a Restaurant object.
     *
     * @param name the name of the restaurant
     * @param merchantNumber the merchant number of the restaurant
     * @param benefitPercentage the benefit percentage of the restaurant
     */
    private Restaurant mapRestaurant(
            String name, String merchantNumber, Percentage benefitPercentage) {
        var restaurant = new Restaurant(merchantNumber, name);
        restaurant.setBenefitPercentage(benefitPercentage);
        return restaurant;
    }
}
