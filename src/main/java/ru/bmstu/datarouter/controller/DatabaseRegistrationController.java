package ru.bmstu.datarouter.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bmstu.datarouter.dto.DbRegistrationRequest;
import ru.bmstu.datarouter.service.DatabaseRegistry;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DatabaseRegistrationController {
    private final DatabaseRegistry registry;

    public DatabaseRegistrationController(DatabaseRegistry registry) {
        this.registry = registry;
    }

    @PostMapping("/dblist")
    public ResponseEntity<Map<String, Object>> registerDatabases(
            @RequestBody @Valid DbRegistrationRequest request) {

        registry.registerDatabases(request);

        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Зарегистрировано баз данных: " + request.getDatabases().size(),
                "databases", request.getDatabases().stream()
                        .map(DbRegistrationRequest.DbConfig::getName)
                        .toList()
        ));
    }
}