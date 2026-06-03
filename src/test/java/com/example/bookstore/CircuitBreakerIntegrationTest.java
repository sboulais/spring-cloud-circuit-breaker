package com.example.bookstore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("client")
@EnableWireMock(@ConfigureWireMock(port = 8090))
class CircuitBreakerIntegrationTest {

    private static final Logger LOG = LoggerFactory.getLogger(CircuitBreakerIntegrationTest.class);

    @Autowired
    private BookService bookService;

    @Test
    void should_ReturnFallback_When_ServiceReturns500() {

        // given
        String expected = "Le service de recommandation de livres est actuellement indisponible.";
        stubFor(get("/recommandations").willReturn(aResponse().withStatus(500)));

        // when
        Mono<String> actual = bookService.getRecommendedBooks();

        StepVerifier
                .create(actual)
                .assertNext(response -> assertEquals(expected, response))
                .verifyComplete();
    }

    @Test
    void should_ReturnFallback_When_ServiceIsTooSlow() {

        // given
        String expected = "Le service de recommandation de livres est actuellement indisponible.";
        stubFor(get("/recommandations").willReturn(aResponse()
                .withStatus(200)
                .withFixedDelay(5000)));

        // when
        Mono<String> actual = bookService.getRecommendedBooks();

        // then
        StepVerifier
                .create(actual)
                .assertNext(response -> assertEquals(expected, response))
                .verifyComplete();
    }

    @Test
    void should_NotReturnFallback_When_ServiceIsHealthy() {

        // given
        String expected = "Lire c'est voyager";

        stubFor(get("/recommandations").willReturn(aResponse()
                .withStatus(200)
                .withBody(expected)
                .withFixedDelay(500)));

        // when
        Mono<String> actual = bookService.getRecommendedBooks();

        // then
        StepVerifier
                .create(actual)
                .assertNext(response -> assertEquals(expected, response))
                .verifyComplete();
    }
}
