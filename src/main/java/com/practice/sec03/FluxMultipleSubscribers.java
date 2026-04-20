package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

public class FluxMultipleSubscribers {

    public static void main(String[] args) {
        var flux = Flux.just(1, 2, 3, 4, 5, 6);

        flux.subscribe(Util.subscriber("sub1"));

        flux.filter(x -> x>7)
                .subscribe(Util.subscriber("sub2"));

        flux.filter(x -> x%2 == 0)
                .map(x -> x+"a")
                .subscribe(Util.subscriber("sub3"));
    }
}
