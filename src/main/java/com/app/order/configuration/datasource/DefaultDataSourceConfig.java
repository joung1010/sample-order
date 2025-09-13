package com.app.order.configuration.datasource;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.app.order.configuration.datasource.properties.DataSourceProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Slf4j
@RequiredArgsConstructor

@Configuration
@ConditionalOnProperty(name = "configuration.datasource.enabled", havingValue = "true", matchIfMissing = true)
public class DefaultDataSourceConfig {

    private final DataSourceProperties properties;


    @Bean
    public DataSource dataSource() {
        log.info("========= data source setting =========");
        log.info("Driver Class Name: {}", properties.getDriverClassName());
        log.info("JDBC URL: {}", properties.getHost());
        log.info("Username: {}", properties.getUsername());

        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setDriverClassName(properties.getDriverClassName());
        hikariConfig.setJdbcUrl(properties.getHost());
        hikariConfig.setUsername(properties.getUsername());
        hikariConfig.setPassword(properties.getPassword());

        hikariConfig.setAutoCommit(properties.isAutoCommit());
        hikariConfig.setConnectionTimeout(properties.getConnectionTimeout());
        hikariConfig.setValidationTimeout(properties.getValidationTimeout());
        hikariConfig.setIdleTimeout(properties.getIdleTimeout());
        hikariConfig.setMaxLifetime(properties.getMaxLifetime());
        hikariConfig.setMaximumPoolSize(properties.getMaximumPoolSize());
        hikariConfig.setMinimumIdle(properties.getMinimumIdle());
        hikariConfig.setKeepaliveTime(properties.getKeepaliveTime());

        log.info("========= data source setting end =========");
        return new HikariDataSource(hikariConfig);
    }
}
