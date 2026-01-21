package com.example.url_shortener.modules.url.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name="urls")
public class UrlEntity {

    @Id
    @Column(name = "short_code", unique = true)
    private String shortCode;

    @Column(name = "long_url")
    private String longUrl;

    @CreationTimestamp
    private LocalDateTime createdAt = LocalDateTime.now();

}
