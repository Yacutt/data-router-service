package ru.bmstu.datarouter.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.bmstu.datarouter.dto.DataRequest;

import java.util.List;
import java.util.UUID;

@Service
public class DataService {

    private final List<JdbcTemplate> templates;
    private final Router router;

    public DataService(
            JdbcTemplate jdbcTemplate1,
            JdbcTemplate jdbcTemplate2,
            JdbcTemplate jdbcTemplate3,
            Router router) {
        this.templates = List.of(jdbcTemplate1, jdbcTemplate2, jdbcTemplate3);
        this.router = router;
    }

    @Transactional
    public UUID saveData(DataRequest request) {
        int dbIndex = router.resolveDbIndex(request.getType());
        JdbcTemplate template = templates.get(dbIndex);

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