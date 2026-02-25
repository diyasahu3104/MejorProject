package com.MentorMate.Meeting_Doubt.service;
import com.MentorMate.Meeting_Doubt.entity.MeetingStatus;
import com.MentorMate.Meeting_Doubt.entity.Meeting;
import com.MentorMate.Meeting_Doubt.repository.MeetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class MeetingService {

    @Autowired
    private MeetingRepository meetingRepository;

    // ⭐ Student creates meeting request
    public Meeting createMeetingRequest(Meeting meeting) {

        meeting.setStatus(MeetingStatus.PENDING);
        return meetingRepository.save(meeting);
    }

    // ⭐ Guide approves meeting
    public Meeting approveMeeting(Long meetingId, String scheduledTime) {

        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new RuntimeException("Meeting not found"));

        if (meeting.getStatus() != MeetingStatus.PENDING) {
            throw new RuntimeException("Meeting already processed");
        }

        LocalDateTime dateTime = LocalDateTime.parse(scheduledTime);

        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Scheduled time must be in future");
        }

        meeting.setScheduledTime(dateTime);

        String uniqueRoom = "mentorMate-" +
                meeting.getStudentId() + "-" +
                meeting.getGuideId() + "-" +
                UUID.randomUUID().toString().substring(0, 8);

        meeting.setMeetingLink("https://meet.jit.si/" + uniqueRoom);

        meeting.setStatus(MeetingStatus.APPROVED);

        return meetingRepository.save(meeting);
    }
    public List<Meeting> getPendingMeetingsForGuide(Long guideId) {

        return meetingRepository.findByGuideIdAndStatus(
                guideId,
                MeetingStatus.PENDING
        );
    }
    // ⭐ Guide rejects meeting
    public Meeting rejectMeeting(Long meetingId) {

        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new RuntimeException("Meeting not found"));

        meeting.setStatus(MeetingStatus.REJECTED);

        return meetingRepository.save(meeting);
    }
    public List<Meeting> getApprovedMeetingsForStudent(Long studentId) {

        return meetingRepository.findByStudentIdAndStatus(
                studentId,
                MeetingStatus.APPROVED
        );
    }

    // ⭐ Get meetings by student
    public List<Meeting> getStudentMeetings(Long studentId) {


        return meetingRepository.findByStudentId(studentId);
    }

    // ⭐ Get meetings by guide
    public List<Meeting> getGuideMeetings(Long guideId) {

        return meetingRepository.findByGuideId(guideId);
    }

    public Meeting completeMeeting(Long meetingId) {

        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new RuntimeException("Meeting not found"));

        meeting.setStatus(MeetingStatus.COMPLETED);

        return meetingRepository.save(meeting);
    }
    public List<Meeting> getAllMeetingsForStudent(Long studentId) {
        return meetingRepository.findByStudentId(studentId);
    }
    public Meeting cancelMeeting(Long meetingId) {

        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new RuntimeException("Meeting not found"));

        if (meeting.getStatus() == MeetingStatus.APPROVED) {
            throw new RuntimeException("Cannot cancel approved meeting");
        }

        meeting.setStatus(MeetingStatus.REJECTED);

        return meetingRepository.save(meeting);
    }
}
