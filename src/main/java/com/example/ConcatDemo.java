package com.example;

import reactor.core.publisher.Flux;

public class ConcatDemo {
    public static void main(String[] args) {
        System.out.println("=== CONCAT OPERATOR ===");
        Flux<Integer> first = Flux.just(1, 2, 3);
        Flux<Integer> second = Flux.just(4, 5, 6);

        Flux.concat(first, second)
            .subscribe(System.out::println);
    }
}
