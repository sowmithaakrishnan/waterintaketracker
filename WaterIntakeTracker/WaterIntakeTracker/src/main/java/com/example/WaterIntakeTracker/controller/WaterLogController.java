package com.example.WaterIntakeTracker.controller;

import com.example.WaterIntakeTracker.models.User;
import com.example.WaterIntakeTracker.models.WaterLog;
import com.example.WaterIntakeTracker.services.UserService;
import com.example.WaterIntakeTracker.services.WaterLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/water")
public class WaterLogController {

    @Autowired
    private WaterLogService waterLogService;

    @Autowired
    private UserService userService;

    @PostMapping("/log")
    public WaterLog logWater(@RequestBody WaterLog log, Principal principal) {
        User user = userService.getByUsername(principal.getName());
        log.setUser(user);
        return waterLogService.logWater(log);
    }

    @GetMapping("/today")
    public List<WaterLog> getTodayLogs(Principal principal) {
        User user = userService.getByUsername(principal.getName());
        return waterLogService.getTodayLogs(user);
    }
}
