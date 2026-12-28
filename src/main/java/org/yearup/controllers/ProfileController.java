package org.yearup.controllers;

import org.springframework.web.bind.annotation.*;

import org.yearup.service.ProfileService;

@RestController
@RequestMapping("/profile")
@CrossOrigin
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }
}