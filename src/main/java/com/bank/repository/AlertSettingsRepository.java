package com.bank.repository;

import com.bank.entity.AlertSettings;
import com.bank.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertSettingsRepository extends JpaRepository<AlertSettings, Long> {
    
}
