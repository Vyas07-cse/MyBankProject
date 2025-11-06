package com.bank.controller;

import com.bank.entity.*;
import com.bank.service.UserProfileService;
import com.bank.repository.*;
import com.bank.exception.UserNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/user")
public class UserProfileController {

   @Autowired
    private UserProfileService userService;
   @GetMapping("/details/{userId}")
   public UserProfile getProfile(@PathVariable Long userId) {
    return userService.getProfile(userId)
            .orElseThrow(() -> new UserNotFoundException("User with ID " + userId + " not found"));
    
}
   @PatchMapping("/{userId}")
   public ResponseEntity<String> patchProfile(@PathVariable Long userId,
                                                   @RequestBody Map<String, Object> updates) {
       UserProfile updatedProfile = userService.partialUpdate(userId, updates);
       return ResponseEntity.ok("updated Profile Successfully");
   }


   
}