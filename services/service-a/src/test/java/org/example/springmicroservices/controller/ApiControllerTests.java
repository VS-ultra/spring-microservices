package org.example.springmicroservices.controller;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import com.sun.net.httpserver.HttpServer;
import org.example.springmicroservices.service.PostsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(OutputCaptureExtension.class)
class ApiControllerTests {

    @Test
    void sendsGetWithUserIdAndCustomHeaderAndLogsUpstreamErrors(CapturedOutput output) throws Exception {
        HttpServer upstream = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        upstream.createContext("/user-posts", exchange -> {
            try (exchange) {
                if (!"GET".equals(exchange.getRequestMethod())
                        || !"TestHeader".equals(exchange.getRequestHeaders().getFirst("Custom-Header"))) {
                    exchange.sendResponseHeaders(400, -1);
                    return;
                }
                if (!"id=42".equals(exchange.getRequestURI().getQuery())) {
                    exchange.sendResponseHeaders(500, -1);
                    return;
                }
                byte[] body = "Posts for user 42".getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
            }
        });
        upstream.start();

        try {
            PostsService postsService = new PostsService(
                    WebClient.builder(), "http://127.0.0.1:" + upstream.getAddress().getPort());
            ApiController controller = new ApiController(postsService);
            assertEquals("Posts for user 42", controller.getPosts(42).block(Duration.ofSeconds(5)));
            assertThrows(WebClientResponseException.InternalServerError.class,
                    () -> controller.getPosts(43).block(Duration.ofSeconds(5)));
            assertTrue(output.getErr().contains("Some error happened"));
        } finally {
            upstream.stop(0);
        }
    }
}
