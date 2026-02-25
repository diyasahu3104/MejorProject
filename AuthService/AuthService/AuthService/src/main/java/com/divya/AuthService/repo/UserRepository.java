package com.divya.AuthService.repo;

import com.divya.AuthService.entity.TeacherProfile;
import com.divya.AuthService.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserId(String userId);
    List<User> findByRole(String role);
    Optional<User> findByEmail(String email);
    List<User> findByRoleAndStatus(String role, String status);


}
