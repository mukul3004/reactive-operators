package com.example;

import reactor.core.publisher.Flux;

public class FilterDemo {
    public static void main(String[] args) {
        System.out.println("=== FILTER OPERATOR ===");
        Flux.just(1, 2, 3, 4, 5)
            .filter(i -> i % 2 == 0) // only even numbers
            .subscribe(System.out::println); // prints 2, 4
    }
}
