package org.example.springmicroservices.order.controller;

import java.util.concurrent.CompletableFuture;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springmicroservices.order.dto.OrderDto;
import org.example.springmicroservices.order.service.OrderPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderPublisher publisher;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CompletableFuture<OrderDto> createOrder(@Valid @RequestBody OrderDto order) {
        return publisher.publish(order).handle((result, error) -> {
            if (error != null) {
                log.warn("Unable to confirm publication of order {} to both brokers", order.orderId(), error);
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Could not confirm both publications");
            }
            return order;
        });
    }
}
