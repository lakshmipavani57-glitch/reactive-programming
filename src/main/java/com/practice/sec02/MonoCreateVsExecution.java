package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoCreateVsExecution {

    private static final Logger log = LoggerFactory.getLogger(MonoCreateVsExecution.class);

    public static void main(String[] args) {
        getName(); //Even if we did not subscribe, method execution started for creating publisher
                //.subscribe(Util.subscriber());

        //If we want to delay even publisher creation also until we subscribe, we can use Mono.defer
        //for delaying publisher execution, we use fromSupplier as seen before
    }

    private static Mono<String> getName() {
        log.info("Started execution");
        return Mono.fromSupplier(() -> {
            log.info("generating name");
            return Util.faker().name().firstName();
        });
    }
}
