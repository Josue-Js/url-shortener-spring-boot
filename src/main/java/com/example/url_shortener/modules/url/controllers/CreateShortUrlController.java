package com.example.url_shortener.modules.url.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.url_shortener.modules.url.dto.CreateUrlDTO;
import com.example.url_shortener.modules.url.entities.UrlEntity;
import com.example.url_shortener.modules.url.useCases.CreateShortUrlUseCase;

@RestController
@RequestMapping("/url")
public class CreateShortUrlController {


    @Autowired
    private CreateShortUrlUseCase createShortUrlUseCase;


    @PostMapping("/")
    public ResponseEntity<UrlEntity> create(@RequestBody CreateUrlDTO createUrlDTO) {

        var url = this.createShortUrlUseCase.execute(createUrlDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(url);
    }

}
