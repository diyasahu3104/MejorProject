package com.divya.AuthService.service;

import com.divya.AuthService.entity.User;
import com.divya.AuthService.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private UserRepository userRepository;
    public List<User> getPendingMentors() {
        return userRepository.findByRoleAndStatus("ROLE_MENTOR", "PENDING");
    }

    // Approve mentor
    public void approveMentor(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus("APPROVED");
        userRepository.save(user);
    }

    // Reject mentor
    public void rejectMentor(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus("REJECTED");
        userRepository.save(user);
    }
}
