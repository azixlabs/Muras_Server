package com.murasai.controller;

import com.murasai.dto.AnalyticsDto;
import com.murasai.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final UserDataService userDataService;

    @GetMapping
    public AnalyticsDto analytics() {
        return userDataService.getAnalytics();
    }
}
