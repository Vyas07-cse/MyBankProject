package com.bank.repository;

import com.bank.entity.UserProfile;
import com.bank.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

	Optional<UserProfile> findByUser_UserId(Long userId);
    
}
