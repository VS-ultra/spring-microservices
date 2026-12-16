package org.example.springmicroservices.caller.controller;

import lombok.RequiredArgsConstructor;
import org.example.springmicroservices.caller.service.ProviderCallService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CallController {

    private final ProviderCallService providerCallService;

    @GetMapping("/call-other-service")
    public String callOtherService() {
        return providerCallService.callProvider();
    }
}
