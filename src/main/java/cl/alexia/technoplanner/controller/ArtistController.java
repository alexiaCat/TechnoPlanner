package cl.alexia.technoplanner.controller;

import cl.alexia.technoplanner.service.ArtistService;
import cl.alexia.technoplanner.dto.ArtistResponseDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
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
            @RequestParam(defaultValue = "5")
            @Min(value = 1, message = "El límite mínimo es 1")
            @Max(value = 100, message = "El límite máximo es 100")
            int limit,

            @RequestParam(defaultValue = "techno")
            @NotBlank(message = "El género es obligatorio")
            String genre,

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "El offset no puede ser negativo")
            int offset) {

        return artistService.getArtists(limit, genre, offset);
    }

}