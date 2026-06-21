package com.murasai.controller;

import com.murasai.dto.UserProfileDto;
import com.murasai.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserDataService userDataService;

    @GetMapping("/profile")
    public UserProfileDto profile() {
        return userDataService.getProfile();
    }
}
