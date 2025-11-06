package com.bank.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity

public class AlertSettings {
    @Id
    private Long userId;

    private boolean transactionAlert;
    private boolean loginAlert;
    private boolean passwordChangeAlert;

    @OneToOne
    private UserProfile user;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public boolean isTransactionAlert() {
        return transactionAlert;
    }

    public void setTransactionAlert(boolean transactionAlert) {
        this.transactionAlert = transactionAlert;
    }

    public boolean isLoginAlert() {
        return loginAlert;
    }

    public void setLoginAlert(boolean loginAlert) {
        this.loginAlert = loginAlert;
    }

    public boolean isPasswordChangeAlert() {
        return passwordChangeAlert;
    }

    public void setPasswordChangeAlert(boolean passwordChangeAlert) {
        this.passwordChangeAlert = passwordChangeAlert;
    }

    public UserProfile getUser() {
        return user;
    }

    public void setUser(UserProfile user) {
        this.user = user;
    }
}
