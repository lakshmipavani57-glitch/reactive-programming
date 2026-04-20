package com.practice.sec03;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * To delay the creation of Flux
 */
public class FluxDefer {

    private static final Logger log = LoggerFactory.getLogger(FluxDefer.class);

    public static void main(String[] args) {
        Flux.defer(() -> Flux.fromIterable(createList())); //Nothing will happen, method also not invoked, means flux not created

        Flux.defer(() -> Flux.fromIterable(createList()))
                .subscribe(Util.subscriber()); //flux will be created and emitted
    }

    public static List<Integer> createList() {
        log.info("started");
        return List.of(1, 2, 3);
    }
}
