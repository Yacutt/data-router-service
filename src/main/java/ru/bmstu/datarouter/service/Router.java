package ru.bmstu.datarouter.service;

import org.springframework.stereotype.Component;
import ru.bmstu.datarouter.service.DatabaseRegistry;

@Component
public class Router {
    private final DatabaseRegistry registry;

    public Router(DatabaseRegistry registry) {
        this.registry = registry;
    }

    public int resolveDbIndex(Integer type) {
        int count = registry.getDbCount();
        if (type == null) return 0;
        return Math.floorMod(type, count);
    }
}