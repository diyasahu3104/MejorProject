package com.MentorMate.Meeting_Doubt.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "meetings")
public class Meeting {
    public Meeting() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student जिसने request किया
    private Long studentId;

    // Guide जिसे request भेजी
    private Long guideId;

    // Meeting title / doubt topic
    private String topic;

    // Online या Offline
    private String meetingMode;
    // ONLINE / OFFLINE

    // Meeting link (Jitsi etc)
    private String meetingLink;

    // Scheduled date & time
    private LocalDateTime scheduledTime;

    // Request status
    @Enumerated(EnumType.STRING)
    private MeetingStatus status;

    // Guide remarks
    private String remarks;

    public Meeting(Long id, Long studentId, Long guideId, String topic, String meetingMode, String meetingLink, LocalDateTime scheduledTime, MeetingStatus status, String remarks) {
        this.id = id;
        this.studentId = studentId;
        this.guideId = guideId;
        this.topic = topic;
        this.meetingMode = meetingMode;
        this.meetingLink = meetingLink;
        this.scheduledTime = scheduledTime;
        this.status = status;
        this.remarks = remarks;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getGuideId() {
        return guideId;
    }

    public void setGuideId(Long guideId) {
        this.guideId = guideId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getMeetingMode() {
        return meetingMode;
    }

    public void setMeetingMode(String meetingMode) {
        this.meetingMode = meetingMode;
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    public void setMeetingLink(String meetingLink) {
        this.meetingLink = meetingLink;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public MeetingStatus getStatus() {
        return status;
    }

    public void setStatus(MeetingStatus status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
