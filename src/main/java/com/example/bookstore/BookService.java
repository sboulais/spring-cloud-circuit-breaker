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

    // Utilise un client HTTP réactif non bloquant permettant la communication
    // asynchrone avec le service de recommandation de livres.
    private final WebClient webClient;

    // Par conséquant, on utilise aussi un circuit breaker réactif.
    private final ReactiveCircuitBreaker circuitBreaker;

    public BookService(ReactiveCircuitBreakerFactory circuitBreakerFactory) {
        webClient = WebClient.builder().baseUrl("http://localhost:8090").build();
        circuitBreaker = circuitBreakerFactory.create("circuitBreaker");
    }

    // Appel le service de recommandation de livres. La requête est protégée
    // par le circuit breaker en cas de d'indisponibilité du service.
    public Mono<String> getRecommendedBooks() {
        return circuitBreaker.run(webClient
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
