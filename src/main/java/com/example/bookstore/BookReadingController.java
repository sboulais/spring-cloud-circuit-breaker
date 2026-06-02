package com.example.bookstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
public class BookReadingController {

    @Autowired
    private BookService bookService;

    @RequestMapping(value = "/list-recommended-without-circuit-breaker")
    public Mono<String> listRecommendedWithoutCircuitBreaker() {
        return WebClient.builder().build()
                .get()
                .uri("http://localhost:8090/recommend")
                .retrieve()
                .bodyToMono(String.class);
    }

    @RequestMapping(value = "/list-recommended")
    public Mono<String> listRecommendedWithCircuitBreaker() {
        return bookService.getRecommendedBooks();
    }
}
