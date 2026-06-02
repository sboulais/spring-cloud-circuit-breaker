package com.example.bookstore;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class BookController {
    @RequestMapping(value = "/recommend")
    public Mono<String> recommend() {
        return Mono.just("La promesse de l'aube (Romain Gary)");
    }
}
