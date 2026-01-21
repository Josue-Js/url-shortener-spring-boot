package com.example.url_shortener.modules.url.useCases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.url_shortener.modules.url.dto.CreateUrlDTO;
import com.example.url_shortener.modules.url.entities.UrlEntity;
import com.example.url_shortener.modules.url.repositories.UrlRepository;
import com.example.url_shortener.modules.url.services.CounterService;

@ExtendWith(MockitoExtension.class)
public class CreateShortUrlUseCaseTest {

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private CounterService counterService;

    @InjectMocks
    private CreateShortUrlUseCase createShortUrlUseCase;

    @Test
    @DisplayName("Should be able to create a new short url")
    public void should_be_able_to_create_a_new_short_url() {
        // Arrange
        var createUrlDTO = new CreateUrlDTO();
        createUrlDTO.setLongUrl("https://github.com/onsi-semog");
        
        when(counterService.increment()).thenReturn(1L);
        when(urlRepository.save(any(UrlEntity.class))).thenAnswer(invocation -> {
            return invocation.getArgument(0);
        });

        // Act
        var result = createShortUrlUseCase.execute(createUrlDTO);

        // Assert
        assertNotNull(result);
        assertEquals("https://github.com/onsi-semog", result.getLongUrl());
        assertNotNull(result.getShortCode());
    }
}
