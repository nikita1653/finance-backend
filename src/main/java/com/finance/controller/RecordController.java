package com.finance.controller;

import com.finance.entity.Record;
import com.finance.entity.Type;
import com.finance.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {

    private final RecordService service;

    public RecordController(RecordService service) {
        this.service = service;
    }

    @PostMapping
    public Record create(@RequestBody Record record) {
        return service.create(record);
    }

    @GetMapping
    public List<Record> getAll() {
        return service.getAll();
    }

    @GetMapping("/type/{type}")
    public List<Record> getByType(@PathVariable Type type) {
        return service.getByType(type);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}