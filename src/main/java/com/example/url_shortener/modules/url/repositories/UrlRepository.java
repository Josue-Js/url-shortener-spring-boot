package com.example.url_shortener.modules.url.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.url_shortener.modules.url.entities.UrlEntity;


public interface UrlRepository extends JpaRepository<UrlEntity, String> {

}
