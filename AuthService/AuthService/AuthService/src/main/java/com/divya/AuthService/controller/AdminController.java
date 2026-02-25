package com.divya.AuthService.controller;

import com.divya.AuthService.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Admin";
    }

    // View Pending Mentors
    @GetMapping("/pending-mentors")
    public Object getPendingMentors() {
        return adminService.getPendingMentors();
    }

    // Approve Mentor
    @PutMapping("/approve/{id}")
    public String approveMentor(@PathVariable Long id) {
        adminService.approveMentor(id);
        return "Mentor Approved Successfully";
    }

    // Reject Mentor
    @PutMapping("/reject/{id}")
    public String rejectMentor(@PathVariable Long id) {
        adminService.rejectMentor(id);
        return "Mentor Rejected";
    }
}
