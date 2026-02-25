package com.divya.AuthService.service;

import com.divya.AuthService.config.JwtUtil;
import com.divya.AuthService.dto.AuthResponse;
import com.divya.AuthService.dto.LoginRequest;
import com.divya.AuthService.dto.RegisterRequest;
import com.divya.AuthService.dto.TeacherProfileRequest;
import com.divya.AuthService.entity.TeacherProfile;
import com.divya.AuthService.entity.User;
import com.divya.AuthService.repo.TeacherProfileRepo;
import com.divya.AuthService.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class AuthService {
    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private TeacherProfileRepo teacherProfileRepo;

    public User registerStudent(RegisterRequest request) {

        User user = new User();
        user.setUserId(request.getUserId());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole("ROLE_STUDENT");
        user.setStatus("ACTIVE");

        return repository.save(user);
    }

    public User registerMentor(RegisterRequest request) {

        User user = new User();
        user.setUserId(request.getUserId());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole("ROLE_MENTOR");
        user.setStatus("PENDING"); // not approved yet

        return repository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        User user = repository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getUserId(), user.getRole());

        return new AuthResponse(token, user.getUserId(), user.getRole());
    }

    public List<User> findByRole(String role) {
        return repository.findByRole(role);
    }
    public List<User> findByRoleAndStatus(String role, String status) {
        return repository.findByRoleAndStatus(role, status);
    }
    public void saveTeacherProfile(TeacherProfileRequest request, MultipartFile file) throws IOException, IOException {

        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String uploadDir = "uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filePath = uploadDir + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        TeacherProfile profile = new TeacherProfile();
        profile.setQualification(request.getQualification());
        profile.setExperience(request.getExperience());
        profile.setLinkedin(request.getLinkedin());
        profile.setResumeUrl(filePath);
        profile.setUser(user);

        teacherProfileRepo.save(profile);
    }
    public void approveMentor(Long userId) {

        User user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus("APPROVED");

        repository.save(user);
    }
}
