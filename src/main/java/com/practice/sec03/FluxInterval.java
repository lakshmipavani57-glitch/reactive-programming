package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

/**
 * Used to emit data at some times intervals
 */
public class FluxInterval {

    public static void main(String[] args) {
        Flux.interval(Duration.ofSeconds(1))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(10); //Here the main thread exits after 10 seconds so we are seeing 10 items,
        //but actually that reactive thread does not stop, it keeps on producing data every second
    }
}
