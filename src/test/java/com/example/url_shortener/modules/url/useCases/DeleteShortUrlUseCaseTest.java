package com.example.url_shortener.modules.url.useCases;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.url_shortener.modules.url.entities.UrlEntity;
import com.example.url_shortener.modules.url.repositories.UrlRepository;

@ExtendWith(MockitoExtension.class)
public class DeleteShortUrlUseCaseTest {

  @Mock
  private UrlRepository urlRepository;

  @InjectMocks
  private DeleteShortUrlUseCase deleteShortUrlUseCase;

  @Test
  @DisplayName("Should delete a short url")
  void shouldDeleteAShortUrl() {
    var id = "b";
    var urlEntity = new UrlEntity();
    urlEntity.setShortCode(id);
    urlEntity.setLongUrl("https://github.com/vito-vitin");

    when(urlRepository.findById(id)).thenReturn(Optional.of(urlEntity));

    deleteShortUrlUseCase.execute(id);
    
    verify(urlRepository).delete(urlEntity);
  }
}