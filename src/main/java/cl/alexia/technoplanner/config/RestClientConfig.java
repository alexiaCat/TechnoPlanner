package cl.alexia.technoplanner.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${musicbrainz.base-url}")
    private String baseUrl;

    @Value("${musicbrainz.user-agent}")
    private String userAgent;

    @Bean
    public RestClient musicBrainzRestClient() {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("User-Agent", userAgent)
                .build();
    }
}
