package cl.alexia.technoplanner.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ArtistResponseDto(
        int count,
        int offset,
        List<ArtistDto> artists
) {}