package com.app.order.configuration.datasource.properties;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "configuration.datasource")
public class DataSourceProperties {

    private String driverClassName;
    private String host;
    private String username;
    private String password;
    private boolean autoCommit;
    private long connectionTimeout;
    private long validationTimeout;
    private long idleTimeout;
    private long maxLifetime;
    private int maximumPoolSize;
    private int minimumIdle;
    private long keepaliveTime;

}
