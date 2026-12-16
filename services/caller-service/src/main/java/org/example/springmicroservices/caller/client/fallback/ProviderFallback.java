package org.example.springmicroservices.caller.client.fallback;

import lombok.extern.slf4j.Slf4j;
import org.example.springmicroservices.caller.client.ProviderClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProviderFallback implements ProviderClient {

    private final String fallbackMessage;

    public ProviderFallback(@Value("${demo.fallback-message}") String fallbackMessage) {
        this.fallbackMessage = fallbackMessage;
    }

    @Override
    public String getMessage() {
        log.warn("Provider call failed. Returning fallback");
        return fallbackMessage;
    }
}
