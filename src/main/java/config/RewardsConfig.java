package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import rewards.RewardNetwork;
import rewards.internal.RewardNetworkImpl;
import rewards.internal.account.AccountRepository;
import rewards.internal.account.JdbcAccountRepository;
import rewards.internal.restaurant.JdbcRestaurantRepository;
import rewards.internal.restaurant.RestaurantRepository;
import rewards.internal.reward.JdbcRewardRepository;
import rewards.internal.reward.RewardRepository;

import javax.sql.DataSource;

@Configuration
public class RewardsConfig {

    private final DataSource dataSource;

    // As this is the only constructor, @Autowired is not needed.
    public RewardsConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public RewardNetwork rewardNetwork(
            AccountRepository accountRepository,
            RestaurantRepository restaurantRepository,
            RewardRepository rewardRepository) {
        return new RewardNetworkImpl(accountRepository, restaurantRepository, rewardRepository);
    }

    @Bean
    public AccountRepository accountRepository() {
        var repository = new JdbcAccountRepository();
        repository.setDataSource(dataSource);
        return repository;
    }

    @Bean
    public RestaurantRepository restaurantRepository() {
        var repository = new JdbcRestaurantRepository();
        repository.setDataSource(dataSource);
        return repository;
    }

    @Bean
    public RewardRepository rewardRepository() {
        var repository = new JdbcRewardRepository();
        repository.setDataSource(dataSource);
        return repository;
    }
}
