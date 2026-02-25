package com.divya.AuthService.controller;

import com.divya.AuthService.dto.TeacherProfileRequest;
import com.divya.AuthService.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
   private AuthService authService;

    @PostMapping("/mentor/profile")
    public String saveMentorProfile(
            @RequestPart("data") TeacherProfileRequest request,
            @RequestPart("resume") MultipartFile file
    ) throws IOException {

        authService.saveTeacherProfile(request, file);
        return "Profile submitted. Awaiting admin approval.";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/admin/approve/{userId}")
    public String approveMentor(@PathVariable Long userId) {
        authService.approveMentor(userId);
        return "Mentor Approved";
    }
}
