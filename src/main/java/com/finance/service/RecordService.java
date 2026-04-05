package com.finance.service;

import com.finance.entity.Record;
import com.finance.entity.Type;
import com.finance.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordService {

    private final RecordRepository repo;

    public RecordService(RecordRepository repo) {
        this.repo = repo;
    }

    public Record create(Record record) {
        return repo.save(record);
    }

    public List<Record> getAll() {
        return repo.findAll();
    }

    public List<Record> getByType(Type type) {
        return repo.findByType(type);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}