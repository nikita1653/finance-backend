package com.finance.service;

import com.finance.entity.Record;
import com.finance.entity.Type;
import com.finance.repository.RecordRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final RecordRepository repo;

    public DashboardService(RecordRepository repo) {
        this.repo = repo;
    }

    public double getIncome() {
        return repo.findByType(Type.INCOME)
                .stream()
                .mapToDouble(Record::getAmount)
                .sum();
    }

    public double getExpense() {
        return repo.findByType(Type.EXPENSE)
                .stream()
                .mapToDouble(Record::getAmount)
                .sum();
    }

    public double getBalance() {
        return getIncome() - getExpense();
    }
}