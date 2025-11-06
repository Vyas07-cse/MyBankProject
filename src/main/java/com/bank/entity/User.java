package com.bank.entity;

import jakarta.persistence.*;

@Entity
public class User {

    @Id
    private Long userId;  // custom/manual ID

    private String username;
    private String password;

    public User() {
        super();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long id) {
        this.userId = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

   
}
