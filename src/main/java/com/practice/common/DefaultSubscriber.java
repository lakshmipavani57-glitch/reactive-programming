package com.practice.common;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultSubscriber<T> implements Subscriber<T> {

    private static final Logger log = LoggerFactory.getLogger(DefaultSubscriber.class);
    private final String name; //As we can have multiple subscribers we are giving a name to each subscriber, to identify easily

    public DefaultSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE); //Requesting implicitly when we do subscribe similar to project reactor
    }

    @Override
    public void onNext(T data) {
        log.info("{} received {}", name, data);
    }

    @Override
    public void onError(Throwable throwable) {
        log.error("{} got error", name, throwable);
    }

    @Override
    public void onComplete() {
        log.info("{} got completed", name);
    }
}
