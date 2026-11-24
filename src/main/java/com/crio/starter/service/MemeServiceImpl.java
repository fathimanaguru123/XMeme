package com.crio.starter.service;

//import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.repository.MemeRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class MemeServiceImpl implements MemeService{

    private final MemeRepository memeRepository;

    @Override
    public MemeEntity createMeme(MemeEntity meme) {

        boolean exists = memeRepository.existsByNameAndUrlAndCaption(
            meme.getName(),
            meme.getUrl(),
            meme.getCaption()
        );

        if (exists) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Meme already exists"
            );
        }

        return memeRepository.save(meme);
    }

    @Override
    public List<MemeEntity> getLatestMemes() {
        return memeRepository.findTop100ByOrderByIdDesc();
    }

    @Override
    public Optional<MemeEntity> getMemeById(String id) {
        return memeRepository.findById(id);
    }
    
}
