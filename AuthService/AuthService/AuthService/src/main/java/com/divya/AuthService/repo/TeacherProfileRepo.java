package com.divya.AuthService.repo;

import com.divya.AuthService.entity.TeacherProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherProfileRepo extends JpaRepository<TeacherProfile,Long> {
}
