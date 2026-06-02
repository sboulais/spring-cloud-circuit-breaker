package com.example.bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;
import static java.time.Duration.ofSeconds;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CircuitBreakerIntegrationTest {

    @Autowired
    private BookService bookService;

    @Test
    void should_ReturnValidResponse_When_CallingGetRecommendedBooks() {

        // when
        Mono<String> actual = bookService.getRecommendedBooks();

        // then
        StepVerifier.create(actual).assertNext(response -> {
            boolean isSuccess = response.contains("promesse");
            boolean isFallback = response.contains("indisponible");
            assertTrue(isSuccess || isFallback);
        }).verifyComplete();
    }

    @Test
    void should_GetResponseWithin5Seconds_When_CallingGetRecommendedBooks() {

        // when
        Mono<String> actual = bookService.getRecommendedBooks();

        // then
        StepVerifier.create(actual.timeout(ofSeconds(5)))
                .expectNextCount(1)
                .verifyComplete();
    }
}
