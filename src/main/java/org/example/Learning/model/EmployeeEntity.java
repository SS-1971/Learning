package org.example.Learning.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

@Data
@Entity
@Table(name = "employee")
public class EmployeeEntity extends BaseEntity<UUID> implements UserDetails {

    // Basic Employee Info
    @Column(name = "first_name", length = 255)
    private String firstName;

    @Column(name = "last_name", length = 255)
    private String lastName;

    @Column(name = "full_name", length = 255)
    private String fullName;

    @Column(name = "email_address", length = 255, unique = true)
    private String emailAddress;

    @Column(name = "contact_number", length = 15)
    private String contactNumber;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "role_id")
    private UUID roleId; // Assuming this maps to a role

    @Column(name = "user_status", length = 20)
    private String userStatus = "new";

    // JWT / Refresh Token Fields
    @Column(name = "refresh_token", length = 512)
    private String refreshToken;

    @Column(name = "refresh_token_expiry")
    private LocalDateTime refreshTokenExpiry;

    @Column(name = "token_version")
    private Integer tokenVersion = 0;

    @Column(name = "device_id")
    private UUID deviceId;

    // Security & Account Lock
    @Column(name = "failed_login_attempts")
    private Integer failedLoginAttempts = 0;

    @Column(name = "is_locked")
    private Boolean isLocked = false;

    @Column(name = "lock_reason", length = 255)
    private String lockReason;

    @Column(name = "lock_time")
    private LocalDateTime lockTime;

    @Column(name = "password_changed_at")
    private LocalDateTime passwordChangedAt;

    // Audit Fields
    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "last_login_ip", length = 50)
    private String lastLoginIp;

    // Optional / extra
    @Column(name = "personal_email", length = 255)
    private String personalEmail;

    @Column(name = "selected_date")
    private LocalDate selectedDate;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // For simplicity, assuming roleId directly maps to a role name.
        // In a real application, you might fetch role details from a Role entity.
        if (this.roleId != null) {
            // Placeholder: Convert UUID roleId to a meaningful role string, e.g., "ROLE_" + roleId.toString()
            // Or, if you have a separate Role entity, fetch the role name.
            return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")); // Default role
        }
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.emailAddress;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Account never expires for now
    }

    @Override
    public boolean isAccountNonLocked() {
        return !this.isLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Credentials never expire for now
    }

    @Override
    public boolean isEnabled() {
        // Assuming "new" or other specific statuses might mean disabled
        return !"disabled".equalsIgnoreCase(this.userStatus);
    }
}
