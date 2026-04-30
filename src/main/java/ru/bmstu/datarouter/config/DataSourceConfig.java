package ru.bmstu.datarouter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource1(
            @Value("${db1.url}") String url,
            @Value("${db1.username}") String username,
            @Value("${db1.password}") String password) {
        return DataSourceBuilder.create().url(url).username(username).password(password).build();
    }

    @Bean
    public JdbcTemplate jdbcTemplate1(DataSource dataSource1) {
        return new JdbcTemplate(dataSource1);
    }

    @Bean
    public DataSource dataSource2(
            @Value("${db2.url}") String url,
            @Value("${db2.username}") String username,
            @Value("${db2.password}") String password) {
        return DataSourceBuilder.create().url(url).username(username).password(password).build();
    }

    @Bean
    public JdbcTemplate jdbcTemplate2(DataSource dataSource2) {
        return new JdbcTemplate(dataSource2);
    }

    @Bean
    public DataSource dataSource3(
            @Value("${db3.url}") String url,
            @Value("${db3.username}") String username,
            @Value("${db3.password}") String password) {
        return DataSourceBuilder.create().url(url).username(username).password(password).build();
    }

    @Bean
    public JdbcTemplate jdbcTemplate3(DataSource dataSource3) {
        return new JdbcTemplate(dataSource3);
    }
}