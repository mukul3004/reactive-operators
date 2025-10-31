package com.example;

import reactor.core.publisher.Flux;
import reactor.util.function.Tuple2;

public class ZipDemo {
    public static void main(String[] args) {
        System.out.println("=== ZIP OPERATOR ===");
        Flux<Integer> numbers = Flux.just(1, 2, 3);
        Flux<String> letters = Flux.just("A", "B", "C");

        Flux<Tuple2<Integer, String>> zipped = Flux.zip(numbers, letters);
        zipped.subscribe(tuple -> 
            System.out.println(tuple.getT1() + " -> " + tuple.getT2())
        );
    }
}
