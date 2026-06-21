package com.murasai.controller;

import com.murasai.dto.WebTestDto;
import com.murasai.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/web-tests")
@RequiredArgsConstructor
public class WebTestsController {

    private final UserDataService userDataService;

    @GetMapping
    public List<WebTestDto> list() {
        return userDataService.getWebTests();
    }
}
