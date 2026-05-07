package ru.bmstu.datarouter.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bmstu.datarouter.dto.DataRequest;
import ru.bmstu.datarouter.service.DataService;

import java.net.URI;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/data")
public class DataController {

    private final DataService dataService;

    public DataController(DataService dataService) {
        this.dataService = dataService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createRecord(@RequestBody @Valid DataRequest request) {
        UUID id = dataService.saveData(request);
        return ResponseEntity.created(URI.create("/api/data/" + id))
                .body(Map.of("id", id,
                        "type", request.getType(),
                        "randomText", request.getRandomText()));
    }
}