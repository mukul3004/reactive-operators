package com.example;

import reactor.core.publisher.Flux;

public class FlatMapDemo {
    public static void main(String[] args) {
        System.out.println("=== FLATMAP OPERATOR ===");
        Flux.just("A", "B")
            .flatMap(letter -> Flux.just(letter + "1", letter + "2"))
            .subscribe(System.out::println);
    }
}
