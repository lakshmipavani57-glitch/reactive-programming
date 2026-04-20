package com.practice.sec02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoSubscribeMethods {

    private static final Logger log = LoggerFactory.getLogger(MonoSubscribeMethods.class);

    public static void main(String[] args) {
        var mono = Mono.just(1);

        //using subscribe from project reactor
        mono.subscribe(i -> log.info("received {}", i),
                err -> log.error("error", err),
                () -> log.info("completed"),
                subscription -> subscription.cancel()); //We are getting subscription object here
                                                                        //and cancelling so it wont emit any data

        //here we are getting data with just subscribe (no need to request explicitly because project reactor
                                                // is requesting on behalf of us as when we subscribe)
    }
}
