package org.example.springmicroservices.provider.controller;

import lombok.RequiredArgsConstructor;
import org.example.springmicroservices.provider.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @GetMapping("/message")
    public String getMessage() {
        return messageService.getMessage();
    }
}
