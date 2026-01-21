package com.example.url_shortener.modules.url.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import com.example.url_shortener.modules.url.useCases.GetShortUrlUseCase;

@RestController
public class GetShortUrlController {

    @Autowired
    private GetShortUrlUseCase getShortUrlUseCase;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @GetMapping("/{shortCode}")
    public RedirectView get(@PathVariable String shortCode) {

        var url = this.getShortUrlUseCase.execute(shortCode);

        return new RedirectView(url) ;
    }
}
