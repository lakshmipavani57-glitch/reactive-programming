package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

/**
 * To make a Flux empty or complete signal
 */
public class FluxEmptyError {

    public static void main(String[] args) {
        Flux.empty()
                .subscribe(Util.subscriber());

        Flux.error(new RuntimeException())
                .subscribe(Util.subscriber());
    }
}
