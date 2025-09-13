package com.app.order.configuration.jpa;


import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QueryDslConfiguration {

    public static final String QUERY_FACTORY_BEAN_NAME = "query-dsl-factory";

    @Bean(QUERY_FACTORY_BEAN_NAME)
    public JPAQueryFactory masterQueryFactory(EntityManager entityManager) {
        return new JPAQueryFactory(entityManager);
    }

}
