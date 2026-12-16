package org.example.springmicroservices.service;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

@Service
@SuppressWarnings("removal") // RestTemplate is required by the exercise.
public class FetchDataService {

    private final org.springframework.web.client.RestTemplate restTemplate;
    private final WebClient webClient;
    private final URI dataUri;

    public FetchDataService(
            WebClient.Builder webClientBuilder, @Value("${service-b.base-url}") String serviceBBaseUrl) {
        this.restTemplate = new org.springframework.web.client.RestTemplate();
        this.webClient = webClientBuilder.build();
        this.dataUri = UriComponentsBuilder.fromUriString(serviceBBaseUrl)
                .pathSegment("data")
                .build()
                .toUri();
    }

    public String fetchWithRestTemplate() {
        return restTemplate.getForObject(dataUri, String.class);
    }

    public Mono<String> fetchWithWebClient() {
        return webClient.get()
                .uri(dataUri)
                .retrieve()
                .bodyToMono(String.class);
    }
}
