package com.bank.repository;

import com.bank.entity.LogHistory;
import com.bank.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LogHistoryRepository extends JpaRepository<LogHistory, Long> {
    List<LogHistory> findByUser(User user);
}
