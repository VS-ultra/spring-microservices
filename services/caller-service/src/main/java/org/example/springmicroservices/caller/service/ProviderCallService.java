package org.example.springmicroservices.caller.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springmicroservices.caller.client.ProviderClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProviderCallService {

    private final ProviderClient providerClient;

    public String callProvider() {
        log.info("Calling provider-service through Feign");
        return providerClient.getMessage();
    }
}
