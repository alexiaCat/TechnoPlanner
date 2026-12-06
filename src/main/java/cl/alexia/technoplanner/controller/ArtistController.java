package cl.alexia.technoplanner.controller;

import cl.alexia.technoplanner.service.ArtistService;
import cl.alexia.technoplanner.dto.ArtistResponseDto;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artists")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping
    public ArtistResponseDto getArtists(
            @RequestParam(defaultValue = "5") int limit,
            @RequestParam(defaultValue = "techno") String genre,
            @RequestParam(defaultValue = "0") int offset) {

        return artistService.getArtists(limit, genre, offset);
    }

}