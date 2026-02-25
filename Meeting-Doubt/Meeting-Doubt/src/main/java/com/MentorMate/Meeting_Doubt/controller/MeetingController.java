package com.MentorMate.Meeting_Doubt.controller;

import com.MentorMate.Meeting_Doubt.entity.Meeting;
import com.MentorMate.Meeting_Doubt.entity.MeetingStatus;
import com.MentorMate.Meeting_Doubt.service.MeetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
@CrossOrigin(origins = "*")
public class MeetingController {

    @Autowired
    private MeetingService meetingService;

    // ===============================
    // 1️⃣ STUDENT APIs
    // ===============================

    // Create meeting request
    @PostMapping("/request")
    public Meeting createMeeting(@RequestBody Meeting meeting) {

        meeting.setStatus(MeetingStatus.PENDING);
        return meetingService.createMeetingRequest(meeting);
    }

    // Get only APPROVED meetings
    @GetMapping("/student/{studentId}/approved")
    public List<Meeting> getApprovedMeetings(@PathVariable Long studentId) {
        return meetingService.getApprovedMeetingsForStudent(studentId);
    }

    // Get ALL meetings (history)
    @GetMapping("/student/{studentId}/all")
    public List<Meeting> getAllStudentMeetings(@PathVariable Long studentId) {
        return meetingService.getAllMeetingsForStudent(studentId);
    }

    // Cancel meeting (before approval)
    @PutMapping("/cancel/{id}")
    public Meeting cancelMeeting(@PathVariable Long id) {
        return meetingService.cancelMeeting(id);
    }

    // ===============================
    // 2️⃣ GUIDE APIs
    // ===============================

    // Approve + Schedule meeting
    @PutMapping("/approve/{id}")
    public Meeting approveMeeting(
            @PathVariable Long id,
            @RequestParam String scheduledTime
    ) {
        return meetingService.approveMeeting(id, scheduledTime);
    }

    // Reject meeting
    @PutMapping("/reject/{id}")
    public Meeting rejectMeeting(@PathVariable Long id) {
        return meetingService.rejectMeeting(id);
    }

    // Mark meeting as completed
    @PutMapping("/complete/{id}")
    public Meeting completeMeeting(@PathVariable Long id) {
        return meetingService.completeMeeting(id);
    }

    // Get all meetings for guide
    @GetMapping("/guide/{guideId}")
    public List<Meeting> getGuideMeetings(@PathVariable Long guideId) {
        return meetingService.getGuideMeetings(guideId);
    }
}