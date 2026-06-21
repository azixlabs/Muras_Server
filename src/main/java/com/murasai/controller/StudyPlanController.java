package com.murasai.controller;

import com.murasai.dto.StudyPlanItemDto;
import com.murasai.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/study-plan")
@RequiredArgsConstructor
public class StudyPlanController {

    private final UserDataService userDataService;

    @GetMapping
    public List<StudyPlanItemDto> studyPlan() {
        return userDataService.getStudyPlan();
    }
}
