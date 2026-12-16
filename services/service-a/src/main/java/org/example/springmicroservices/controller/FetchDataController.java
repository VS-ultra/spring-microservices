package org.example.springmicroservices.controller;

import lombok.RequiredArgsConstructor;
import org.example.springmicroservices.service.FetchDataService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class FetchDataController {

    private final FetchDataService fetchDataService;

    @GetMapping(path = "/fetch-data-resttemplate", produces = MediaType.TEXT_PLAIN_VALUE)
    public String fetchDataWithRestTemplate() {
        return fetchDataService.fetchWithRestTemplate();
    }

    @GetMapping(path = "/fetch-data-webclient", produces = MediaType.TEXT_PLAIN_VALUE)
    public Mono<String> fetchDataWithWebClient() {
        return fetchDataService.fetchWithWebClient();
    }
}
