package com.practice.sec02;

import com.practice.sec01.subscriber.SubscriberImpl;
import org.reactivestreams.Subscriber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

/**
 * Mono.just is used to create publisher if data is already present in memory.
 */
public class MonoJust {
    private static final Logger log = LoggerFactory.getLogger(MonoJust.class);

    public static void main(String[] args) {
        var mono = Mono.just("Pavani");

        log.info("Mono is {}", mono); //does not print data as we did not subscribe

        var subscriber = new SubscriberImpl();
        mono.subscribe(subscriber); //does not print data as we subscribed but not requested

        subscriber.getSubscription().request(10);
        mono.subscribe(subscriber);
    }
}
