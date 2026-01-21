package com.example.url_shortener.modules.url.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.url_shortener.modules.url.entities.UrlEntity;
import com.example.url_shortener.modules.url.repositories.UrlRepository;

@Service
public class GetShortUrlUseCase {

    @Autowired
    private UrlRepository UrlRepository;

    @Cacheable(
        key = "#id",
        value = "short_urls"

    )
    public String execute(String id) {

        UrlEntity url = this.UrlRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("URL não encontrada"));

        return url.getLongUrl();
    }

}
