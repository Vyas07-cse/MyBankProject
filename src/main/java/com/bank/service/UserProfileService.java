package com.bank.service;
import com.bank.repository.*;
import com.bank.entity.*;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService {
    @Autowired
    private UserProfileRepository userProfileRepository;

    public Optional<UserProfile> getProfile(Long userId) {
        return userProfileRepository.findByUser_UserId(userId);
    }
    public UserProfile partialUpdate(Long userId, Map<String, Object> updates) {
        UserProfile existingProfile = userProfileRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        updates.forEach((field, value) -> {
            switch (field) {
                case "address":
                    existingProfile.setAddress((String) value);
                    break;
                case "email":
                    existingProfile.setEmail((String) value);
                    break;
                case "phone":
                    existingProfile.setPhone((String) value);
                    break;
                // add other fields as needed
            }
        });

        return userProfileRepository.save(existingProfile);
    }

    
}
