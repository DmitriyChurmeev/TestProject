package ru.pro.user.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class DataSourceProperty {

    @Value("${datasource.url}")
    private String jdatasourcecUrl;

    @Value("${datasource.username}")
    private String username;
    
    @Value("${datasource.password}")
    private String password;

    @Value("${datasource.schema}")
    private String schema;

    public String getJdatasourcecUrl() {
        return jdatasourcecUrl;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getSchema() {
        return schema;
    }
}
