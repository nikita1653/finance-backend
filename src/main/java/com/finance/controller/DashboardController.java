package com.finance.controller;

import com.finance.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        Map<String, Double> map = new HashMap<>();
        map.put("income", service.getIncome());
        map.put("expense", service.getExpense());
        map.put("balance", service.getBalance());
        return map;
    }
}