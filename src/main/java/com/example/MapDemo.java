package com.example;

import reactor.core.publisher.Flux;

public class MapDemo {
    public static void main(String[] args) {
        System.out.println("=== MAP OPERATOR ===");
        Flux.just(1, 2, 3)
            .map(i -> i * 2) // multiply each value by 2
            .subscribe(System.out::println); // prints 2, 4, 6
    }
}
