package com.example.WaterIntakeTracker.services;

import com.example.WaterIntakeTracker.models.User;
import com.example.WaterIntakeTracker.models.WaterLog;
import com.example.WaterIntakeTracker.repository.WaterLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WaterLogService {
    @Autowired
    private WaterLogRepository waterLogRepository;

    public WaterLog logWater(WaterLog log) {
        return waterLogRepository.save(log);
    }

    public List<WaterLog> getTodayLogs(User user) {
        return waterLogRepository.findByUserAndDate(user, LocalDate.now());
    }
}

