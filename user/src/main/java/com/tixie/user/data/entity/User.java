package com.tixie.user.data.entity;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;

@Entity
@Table(name="USERS")
public class User {

    public static final String USER_ROLE_USER = "USER";
    public static final String USER_ROLE_ADMIN = "ADMIN";


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="US_ID")
    private int usId;

    @Column(name="US_FIRST_NAME", nullable = false, length = 80)
    private String usFirstName;

    @Column(name="US_LAST_NAME", nullable = false, length = 80)
    private String usLastName;

    @Column(name="US_EMAIL", nullable = false, unique = true)
    private String usEmail;

    @Column(name="US_PHONE_NUMBER", nullable = false, unique = true)
    private String usPhoneNumber;

    @CreationTimestamp
    @Column(name="US_CREATED_AT", nullable = false)
    private Timestamp usCreatedAt;

    @UpdateTimestamp
    @Column(name="US_UPDATED_AT", nullable = false)
    private Timestamp usUpdatedAt;

    @Column(name="US_PASSWORD", nullable = false, length = 200)
    private String usPassword;
    
    @Column(name="US_ROLE", nullable = false, length = 200)
    private String usRole;


    public int getUsId() {
        return usId;
    }

    public void setUsId(int usId) {
        this.usId = usId;
    }

    public String getUsFirstName() {
        return usFirstName;
    }

    public void setUsFirstName(String usFirstName) {
        this.usFirstName = usFirstName;
    }

    public String getUsLastName() {
        return usLastName;
    }

    public void setUsLastName(String usLastName) {
        this.usLastName = usLastName;
    }

    public String getUsEmail() {
        return usEmail;
    }

    public void setUsEmail(String usEmail) {
        this.usEmail = usEmail;
    }

    public String getUsPhoneNumber() {
        return usPhoneNumber;
    }

    public void setUsPhoneNumber(String usPhoneNumber) {
        this.usPhoneNumber = usPhoneNumber;
    }

    public Timestamp getUsCreatedAt() {
        return usCreatedAt;
    }

    public void setUsCreatedAt(Timestamp usCreatedAt) {
        this.usCreatedAt = usCreatedAt;
    }

    public Timestamp getUsUpdatedAt() {
        return usUpdatedAt;
    }

    public void setUsUpdatedAt(Timestamp usUpdatedAt) {
        this.usUpdatedAt = usUpdatedAt;
    }

    public String getUsPassword() {
        return usPassword;
    }

    public void setUsPassword(String usPassword) {
        this.usPassword = usPassword;
    }

    public String getUsRole() {
        return usRole;
    }

    public void setUsRole(String usRole) {
        this.usRole = usRole;
    }
}
