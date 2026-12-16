package org.example.springmicroservices.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class PostsService {

    private final WebClient webClient;

    public PostsService(WebClient.Builder webClientBuilder, @Value("${posts.base-url:http://localhost:8080}") String baseUrl) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
    }

    public Mono<String> getPosts(int userId) {
        return webClient.get()
                .uri(builder -> builder.path("/user-posts").queryParam("id", userId).build())
                .header("Custom-Header", "TestHeader")
                .retrieve()
                .bodyToMono(String.class)
                .doOnError(error -> System.err.println("Some error happened"));
    }
}
