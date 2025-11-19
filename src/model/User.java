package model;

import java.time.LocalDateTime;

import enums.Role;

public class User {
    private int userId;
    private String username;
    private String email;
    private String passwordHash; 
    private LocalDateTime createdAt;
    private Role role; 
    private Integer createdBy;  
    private int organizationId; 

    public User(int userId, String username, String email, String passwordHash,Role role,int organizationId) {
    	this.userId = userId;
    	this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.organizationId = organizationId;
    }

    public User(String username, String email, String passwordHash,Role role,Integer organizationId,int createdBy) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.organizationId = organizationId;
        this.createdBy = createdBy;
    }

    public User() {}

	public int getUserId() { 
    	return userId; 
    }
    public void setUserId(int userId) {
    	this.userId = userId;
    }

    public String getUsername() { 
    	return username;
    }
    public void setUsername(String username) { 
    	this.username = username; 
    }

    public String getEmail() { 
    	return email; 
    }
    public void setEmail(String email) { 
    	this.email = email;
    }

    public String getPasswordHash() { 
    	return passwordHash; 
    }
    public void setPasswordHash(String passwordHash) { 
    	this.passwordHash = passwordHash; 
    }

    public LocalDateTime getCreatedAt() { 
    	return createdAt; 
    }
    public void setCreatedAt(LocalDateTime createdAt) { 
    	this.createdAt = createdAt; 
    }
    
    public Role getRole() {
    	return role;
    }
    public void setRole(Role role) {
    	this.role = role;
    }
    
    public int getOrganizationId() {
    	return organizationId;
    }
    public void setOrganizationId(int organizationId) {
    	this.organizationId = organizationId;
    }
    
    public Integer getCreatedBy() {
    	return createdBy;
    }
    public void setCreatedBy(Integer createdBy) {
    	this.createdBy = createdBy;
    }
    
    public boolean isGlobalAdmin() { 
    	return role == Role.GLOBAL_ADMIN; 
    }
    public boolean isAdmin() { 
    	return role == Role.ADMIN; 
    }
    public boolean isNormalUser() { 
    	return role == Role.USER; 
    }

}
