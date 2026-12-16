package org.example.springmicroservices.caller.client;

import org.example.springmicroservices.caller.client.fallback.ProviderFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "provider-service", fallback = ProviderFallback.class)
public interface ProviderClient {

    @GetMapping("/message")
    String getMessage();
}
