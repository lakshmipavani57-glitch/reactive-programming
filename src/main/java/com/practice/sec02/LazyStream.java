package com.practice.sec02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Stream;

/**
 * If we do not use terminal operator, then stream operators will not execute.
 */
public class LazyStream {

    private static final Logger log = LoggerFactory.getLogger(LazyStream.class);

    public static void main(String[] args) {
        Stream.of(1, 2, 3)
                .peek(x -> log.info("received {}", x))
                .toList();
    }
}
