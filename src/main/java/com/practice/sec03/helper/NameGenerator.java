package com.practice.sec03.helper;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.IntStream;

public class NameGenerator {

    //Traditional way
    public static List<String> getNames(int count) {
        return IntStream.rangeClosed(1, count)
                .mapToObj(i -> generateName())
                .toList();
    }

    //Reactive way
    public static Flux<String> getNamesReactive(int count) {
        return Flux.range(1, count)
                .map(i -> generateName());
    }

    private static String generateName() {
        Util.sleepSeconds(1);
        return Util.faker().name().firstName();
    }
}
