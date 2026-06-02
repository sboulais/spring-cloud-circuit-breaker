package com.example.bookstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    // End point qui recommande des livres
    @RequestMapping(value = "/recommend")
    public Mono<String> recommend() {
        return Mono.just("La promesse de l'aube (Romain Gary)");
    }

    // End point qui appel le service de recommandation
    // sans circuit-breaker
    @RequestMapping(value = "/list-recommended-without-circuit-breaker")
    public Mono<String> listRecommendedWithoutCircuitBreaker() {
        return WebClient.builder().build()
                .get()
                .uri("http://localhost:8090/recommend")
                .retrieve()
                .bodyToMono(String.class);
    }

    // End point qui appel le service de recommandation
    // avec circuit-breaker
    @RequestMapping(value = "/list-recommended")
    public Mono<String> listRecommendedWithCircuitBreaker() {
        return bookService.getRecommendedBooks();
    }
}
