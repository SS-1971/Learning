package org.example.Learning.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EmployeeDto extends BaseDto<UUID> implements Serializable {

    private String firstName;
    private String lastName;
    private String fullName;
    private String emailAddress;
    private String contactNumber;
    private LocalDate dob;
    private String password;
    private UUID roleId;
    private String userStatus;

    // JWT / Refresh Token
    private String refreshToken;
    private LocalDateTime refreshTokenExpiry;
    private Integer tokenVersion;
    private UUID deviceId;

    // Security / Lock
    private Integer failedLoginAttempts;
    private Boolean isLocked;
    private String lockReason;
    private LocalDateTime lockTime;
    private LocalDateTime passwordChangedAt;

    // Audit
    private LocalDateTime lastLoginAt;
    private String lastLoginIp;

    private String personalEmail;
    private LocalDate selectedDate;
}
