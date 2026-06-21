package com.murasai.controller;

import com.murasai.dto.GenerateTestRequest;
import com.murasai.dto.TestResultDto;
import com.murasai.service.UserDataService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class TestsController {

    private final UserDataService userDataService;

    @GetMapping
    public List<TestResultDto> list() {
        return userDataService.getTests();
    }

    @PostMapping("/generate")
    public TestResultDto generate(@Valid @RequestBody GenerateTestRequest request) {
        return userDataService.generateTest(request);
    }
}
