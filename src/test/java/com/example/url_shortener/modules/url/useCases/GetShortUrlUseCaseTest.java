package com.example.url_shortener.modules.url.useCases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
public class GetShortUrlUseCaseTest {

  @Mock
  private UrlRepository urlRepository;

  @InjectMocks
  private GetShortUrlUseCase getShortUrlUseCase;

  @Test
  @DisplayName("Should return the full url when a valid id is provided")
  void shouldReturnTheFullUrlWhenAValidIdIsProvided() throws Exception {
    var fullUrl = "https://github.com/vito-vitin";
    var id = "b";
    var urlEntity = new UrlEntity();
    urlEntity.setShortCode(id);
    urlEntity.setLongUrl(fullUrl);

    when(urlRepository.findById(id)).thenReturn(Optional.of(urlEntity));

    var result = getShortUrlUseCase.execute(id);

    assertEquals(fullUrl, result);
  }

  @Test
  @DisplayName("Should throw an exception when an invalid id is provided")
  void shouldThrowAnExceptionWhenAnInvalidIdIsProvided() {
    var id = "invalid-id";

    when(urlRepository.findById(id)).thenReturn(Optional.empty());

    assertThrows(Exception.class, () -> {
      getShortUrlUseCase.execute(id);
    });
  }
}
