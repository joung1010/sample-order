package com.app.order.configuration.jpa;

import jakarta.persistence.EntityManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@EnableJpaRepositories(
        basePackages = {"com.app.order"},
        transactionManagerRef = DefaultJpaConfiguration.JPA_TX_MANAGER_BEAN_NAME
)
@Configuration
public class DefaultJpaConfiguration {
    public static final String JPA_TX_MANAGER_BEAN_NAME = "jpa-tx-manager";


    @Bean(name = JPA_TX_MANAGER_BEAN_NAME)
    public PlatformTransactionManager jpaTransactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
