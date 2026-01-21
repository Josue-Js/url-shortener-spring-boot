package com.example.url_shortener.modules.url.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.url_shortener.modules.url.repositories.UrlRepository;

@Service
public class DeleteShortUrlUseCase {

    @Autowired
    private UrlRepository UrlRepository;


    public void execute(String id) {

        var url = this.UrlRepository.findById(id).orElseThrow();

        this.UrlRepository.delete(url);

    }
}
