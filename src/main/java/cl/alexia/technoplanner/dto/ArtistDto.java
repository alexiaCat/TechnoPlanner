package cl.alexia.technoplanner.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

//ignorar los atributos del JSON que no hemos definido
@JsonIgnoreProperties(ignoreUnknown = true)
public record ArtistDto(
        String id,
        String name,
        String country,
        String type
) {}