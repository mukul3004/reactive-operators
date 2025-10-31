package com.example;

import reactor.core.publisher.Flux;

public class ReduceDemo {
    public static void main(String[] args) {
        System.out.println("=== REDUCE OPERATOR ===");
        Flux.just(1, 2, 3, 4)
            .reduce(0, (sum, item) -> sum + item)
            .subscribe(System.out::println);
    }
}
