package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

/**
 * It can be used as for loop in reactive programming
 */
public class FluxRange {

    public static void main(String[] args) {
        Flux.range(1, 10)
                .subscribe(Util.subscriber()); //produces 1 to 10

        Flux.range(3, 10)
                .subscribe(Util.subscriber()); //produce 3 to 12

        //Generate 10 random first names
        Flux.range(1, 10)
                .map(x -> Util.faker().name().firstName())
                .subscribe(Util.subscriber());
    }
}
