package com.bank.repository;

import com.bank.entity.KycDetails;
import com.bank.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface KycDetailsRepository extends JpaRepository<KycDetails, Long> {
    
}
