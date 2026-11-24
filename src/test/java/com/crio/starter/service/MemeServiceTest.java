
package com.crio.starter.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.repository.MemeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@ExtendWith(MockitoExtension.class)
class MemeServiceTest {

    @Mock
    private MemeRepository memeRepository;

    @InjectMocks
    private MemeServiceImpl memeService;

    @Test
    void createMemeSuccessfully() {

        MemeEntity meme = new MemeEntity();
        meme.setName("Ashok Kumar");
        meme.setUrl("https://example.com/meme.jpg");
        meme.setCaption("First meme");

        MemeEntity savedMeme = new MemeEntity();
        savedMeme.setId("123");
        savedMeme.setName("Ashok Kumar");
        savedMeme.setUrl("https://example.com/meme.jpg");
        savedMeme.setCaption("First meme");

        when(memeRepository.existsByNameAndUrlAndCaption(
                "Ashok Kumar",
                "https://example.com/meme.jpg",
                "First meme"
        )).thenReturn(false);

        when(memeRepository.save(meme)).thenReturn(savedMeme);

        MemeEntity result = memeService.createMeme(meme);

        assertEquals("123", result.getId());
        verify(memeRepository).save(meme);
    }

    @Test
    void createDuplicateMemeThrowsConflict() {

        MemeEntity meme = new MemeEntity();
        meme.setName("Ashok Kumar");
        meme.setUrl("https://example.com/meme.jpg");
        meme.setCaption("First meme");

        when(memeRepository.existsByNameAndUrlAndCaption(
                "Ashok Kumar",
                "https://example.com/meme.jpg",
                "First meme"
        )).thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memeService.createMeme(meme)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());

        verify(memeRepository, never()).save(any(MemeEntity.class));
    }
}

