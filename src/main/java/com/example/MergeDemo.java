package com.example;

import reactor.core.publisher.Flux;

public class MergeDemo {
    public static void main(String[] args) {
        System.out.println("=== MERGE OPERATOR ===");
        Flux<Integer> stream1 = Flux.just(1, 3, 5);
        Flux<Integer> stream2 = Flux.just(2, 4, 6);

        Flux.merge(stream1, stream2)
            .subscribe(System.out::println);
    }
}
