package org.example.springmicroservices.provider.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageService {

    private final String message;

    public MessageService(@Value("${demo.message}") String message) {
        this.message = message;
    }

    public String getMessage() {
        log.info("Provider received GET /message");
        return message;
    }
}
