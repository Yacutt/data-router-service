package ru.bmstu.datarouter.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.bmstu.datarouter.dto.DataRequest;
import ru.bmstu.datarouter.exception.ServiceUnavailableException;

import java.util.UUID;

@Service
public class DataService {
    private final DatabaseRegistry registry;
    private final Router router;

    public DataService(DatabaseRegistry registry, Router router) {
        this.registry = registry;
        this.router = router;
    }

    public UUID saveData(DataRequest request) {
        if (!registry.isConfigured()) {
            throw new ServiceUnavailableException("Сервис не настроен: базы данных не зарегистрированы");
        }

        int dbIndex = router.resolveDbIndex(request.getType());
        JdbcTemplate template = registry.getTemplate(dbIndex);

        UUID id = UUID.randomUUID();
        template.update(
                "INSERT INTO data_records (id, type, random_text) VALUES (?, ?, ?)",
                id,
                request.getType(),
                request.getRandomText()
        );
        return id;
    }
}