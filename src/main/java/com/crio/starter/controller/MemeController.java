
package com.crio.starter.controller;

import java.util.List;
import java.util.Map;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.service.MemeService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/memes")
@RequiredArgsConstructor
public class MemeController {

    private final MemeService memeService;

    // POST /memes/
    // Create a new meme.
    @PostMapping({"", "/"})
    public Map<String, String> createMeme(@RequestBody MemeEntity meme) {


        if (meme.getName() == null || meme.getName().trim().isEmpty()
            || meme.getUrl() == null || meme.getUrl().trim().isEmpty()
            || meme.getCaption() == null || meme.getCaption().trim().isEmpty()) {

        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Name, URL and caption are required"
        );
    }
        MemeEntity savedMeme = memeService.createMeme(meme);

        return Map.of("id", savedMeme.getId());
    }

    // GET /memes/
    // Fetch the latest 100 memes.
    @GetMapping({"", "/"})
    public List<MemeEntity> getLatestMemes() {

        return memeService.getLatestMemes();
    }

    // GET /memes/{id}
    // Fetch a particular meme.
    @GetMapping("/{id}")
    public MemeEntity getMemeById(@PathVariable String id) {

        return memeService.getMemeById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Meme not found"
                ));
    }
}

