package ru.bmstu.datarouter.service;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.bmstu.datarouter.dto.DbRegistrationRequest;
import javax.sql.DataSource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DatabaseRegistry {

    private volatile Map<Integer, DataSource> dataSources = new ConcurrentHashMap<>();
    private volatile Map<Integer, JdbcTemplate> jdbcTemplates = new ConcurrentHashMap<>();
    private final AtomicInteger dbCount = new AtomicInteger(0);

    public synchronized void registerDatabases(DbRegistrationRequest request) {
        Map<Integer, DataSource> newSources = new ConcurrentHashMap<>();
        Map<Integer, JdbcTemplate> newTemplates = new ConcurrentHashMap<>();

        var configs = request.getDatabases();
        for (int i = 0; i < configs.size(); i++) {
            var config = configs.get(i);
            String url = "jdbc:" + config.getUri();

            DataSource ds = DataSourceBuilder.create()
                    .url(url)
                    .username(config.getUser())
                    .password(config.getPassword())
                    .driverClassName("org.postgresql.Driver")
                    .build();

            newSources.put(i, ds);
            newTemplates.put(i, new JdbcTemplate(ds));
        }

        dataSources.values().forEach(this::safeClose);

        this.dataSources = newSources;
        this.jdbcTemplates = newTemplates;
        this.dbCount.set(configs.size());
    }

    public JdbcTemplate getTemplate(int index) {
        return jdbcTemplates.get(index);
    }

    public int getDbCount() {
        return dbCount.get();
    }

    public boolean isConfigured() {
        return dbCount.get() > 0;
    }

    private void safeClose(DataSource ds) {
        if (ds instanceof AutoCloseable ac) {
            try {
                ac.close();
            } catch (Exception e) {
                System.err.println("Ошибка при закрытии DataSource: " + e.getMessage());
            }
        }
    }
}