package com.example.bookstore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.circuitbreaker.ReactiveCircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.ReactiveCircuitBreakerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class BookService {

    private static final Logger LOG = LoggerFactory.getLogger(BookService.class);
    private final WebClient webClient;
    private final ReactiveCircuitBreaker recommendedBooksCircuitBreaker;

    public BookService(ReactiveCircuitBreakerFactory circuitBreakerFactory) {
        webClient = WebClient.builder().baseUrl("http://localhost:8090").build();
        recommendedBooksCircuitBreaker = circuitBreakerFactory.create("recommendedBooksCircuitBreaker");
    }

    public Mono<String> getRecommendedBooks() {
        return recommendedBooksCircuitBreaker.run(webClient
                        .get()
                        .uri("/recommend")
                        .retrieve()
                        .bodyToMono(String.class),
                throwable -> {
                    LOG.warn("Le service de recommandation de livres est actuellement indisponible. Veuillez réessayer plus tard.");
                    return Mono.just("Le service de recommandation de livres est actuellement indisponible. Veuillez réessayer plus tard.");
                });
    }
}
