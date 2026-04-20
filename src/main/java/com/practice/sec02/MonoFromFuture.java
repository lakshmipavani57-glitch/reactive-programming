package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

public class MonoFromFuture {

    private static final Logger log = LoggerFactory.getLogger(MonoFromFuture.class);

    public static void main(String[] args) throws InterruptedException {
        Mono.fromFuture(getName())
                .subscribe(Util.subscriber()); //not printing name here because CompletableFuture uses separate fork-join thread pool
                                        // and main thread is exited even before this separate thread completed, so lets delay main thread to see the name
        Util.sleepSeconds(1);

        Mono.fromFuture(getName()); //it will execute method even if we did not subscribe, because by default completablefuture is not lazy,
                                    // to make it lazy we need to use Supplier of CompletableFuture

        Mono.fromFuture(() -> getName()); //method wont be executed as we used Supplier
    }

    private static CompletableFuture<String> getName() {
        return CompletableFuture.supplyAsync(() -> {
            log.info("generating name");
            return Util.faker().commerce().productName();
        });
    }
}