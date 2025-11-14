package org.atyrpa.cassandrademo.domain;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.format.DateTimeFormatter;


@Table("users_tbl")
public class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @PrimaryKey
    @Column("email")
    private final String email;
    @Column("password")
    private String password;
    @Column("roles")
    private String roles;
    @Column("created_at")
    private String createdAt;

    public User(String email, String password, String roles) {
        this.email = email;
        this.password = password;
        this.roles = roles;
        this.createdAt = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "email: " + email + '\'' +
                "password: " + password + '\'' +
                "createdAt: " + createdAt;
    }
}
