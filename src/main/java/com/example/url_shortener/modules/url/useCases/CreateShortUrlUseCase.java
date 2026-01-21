package com.example.url_shortener.modules.url.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.url_shortener.modules.url.dto.CreateUrlDTO;
import com.example.url_shortener.modules.url.entities.UrlEntity;
import com.example.url_shortener.modules.url.repositories.UrlRepository;
import com.example.url_shortener.modules.url.services.CounterService;
import com.example.url_shortener.modules.url.utils.HashIdGenerator;

@Service
public class CreateShortUrlUseCase {


    @Autowired
    private UrlRepository UrlRepository;

    @Autowired
    private CounterService counterService;


    public UrlEntity execute(CreateUrlDTO createUrlDTO ) {


        var id = this.counterService.increment();
        var shortCode = HashIdGenerator.encode(id);

        var urlEntity = new UrlEntity();
        urlEntity.setLongUrl(createUrlDTO.getLongUrl());
        urlEntity.setShortCode(shortCode);

        this.UrlRepository.save(urlEntity);


        return urlEntity;
    }
}
