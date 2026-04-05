package com.finance.repository;

import com.finance.entity.Record;
import com.finance.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {
    List<Record> findByType(Type type);
}