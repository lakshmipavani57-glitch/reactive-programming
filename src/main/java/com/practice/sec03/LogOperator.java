package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

/**
 * Log is an operator in Flux and is similar to peek() in stream processing,
 * used to debug and see values being processed by operators
 */
public class LogOperator {

    public static void main(String[] args) {
        Flux.range(1, 5)
                .log("from range")
                .filter(x-> x%2 ==0)
                .log("after filter")
                .subscribe(Util.subscriber());
    }
}
