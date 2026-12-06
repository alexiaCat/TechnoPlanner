package cl.alexia.technoplanner.service;
import cl.alexia.technoplanner.dto.ArtistResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class ArtistService {

    private final RestClient restClient;

    public ArtistService(RestClient restClient) {
        this.restClient = restClient;
    }

    public ArtistResponseDto getArtists(int limit,String genre, int offset) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/artist/")
                        .queryParam("query", "tag:" + genre)
                        .queryParam("fmt", "json")
                        .queryParam("limit", limit)
                        .queryParam("offset", offset)
                        .build())
                .retrieve()
                .body(ArtistResponseDto.class);
    }
}