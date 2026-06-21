package com.murasai.controller;

import com.murasai.dto.StatsDto;
import com.murasai.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatsController {

    private final UserDataService userDataService;

    @GetMapping
    public StatsDto stats() {
        return userDataService.getStats();
    }
}
