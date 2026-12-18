package rewards;

import config.RewardsConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.testcontainers.postgresql.PostgreSQLContainer;

import javax.sql.DataSource;

@Configuration
@Import(RewardsConfig.class)
public class TestInfrastructureConfig {

    @Bean(initMethod = "start", destroyMethod = "stop")
    public PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer("postgres:16-alpine")
                .withDatabaseName("rewards")
                .withUsername("rewards")
                .withPassword("rewards");
    }

    /** Creates a PostgreSQL "rewards" database populated with test data for fast testing */
    @Bean
    public DataSource dataSource(PostgreSQLContainer postgresContainer) {
        var dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl(postgresContainer.getJdbcUrl());
        dataSource.setUsername(postgresContainer.getUsername());
        dataSource.setPassword(postgresContainer.getPassword());

        new ResourceDatabasePopulator(
                        new ClassPathResource("db/schema.sql"),
                        new ClassPathResource("db/data.sql"))
                .execute(dataSource);

        return dataSource;
    }
}
