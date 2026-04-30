package ru.bmstu.datarouter.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Router {

    private final int dbCount;

    public Router(@Value("${app.db-count}") int dbCount) {
        this.dbCount = dbCount;
    }

    public int resolveDbIndex(Integer type) {
        if (type == null) return 0;
        return Math.floorMod(type, dbCount);
    }
}