package com.example.WaterIntakeTracker.repository;

import com.example.WaterIntakeTracker.models.WaterLog;
import com.example.WaterIntakeTracker.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface WaterLogRepository extends JpaRepository<WaterLog, Long> {
    List<WaterLog> findByUserAndDate(User user, LocalDate date);
}
