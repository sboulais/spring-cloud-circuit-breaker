package com.example.bookstore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;
import static java.time.Duration.ofSeconds;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CircuitBreakerIntegrationTest {

    private static final Logger LOG = LoggerFactory.getLogger(CircuitBreakerIntegrationTest.class);

    @Autowired
    private BookService bookService;

    /**
     * Ce test vérifie que la méthode getRecommendedBooks() retourne une
     * réponse dans les 5 secondes.
     */
    @Test
    void should_GetResponseWithin5Seconds_When_CallingGetRecommendedBooks() {

        // when
        Mono<String> actual = bookService.getRecommendedBooks().timeout(ofSeconds(5));

        // then
        StepVerifier.create(actual).assertNext(response -> {
            LOG.info(response);
            boolean isSuccess = response.contains("promesse");
            boolean isFallback = response.contains("indisponible");
            assertTrue(isSuccess || isFallback);
        }).verifyComplete();
    }
}
