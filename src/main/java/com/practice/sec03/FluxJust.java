package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * Flux emits 0 to N items
 * It may or may not produce Oncomplete signal because sometimes it can be never ending stream
 *
 * IMP THING TO NOTE:
 * Mono and Flux are not Data Structures like list - because list stores data in memory, but Mono/Flux does not store data,
 * They just transfer data from one place to other
 * List -- Water Bottle
 * Mono/Flux --- Water Pipe
 */
public class FluxJust {

    public static void main(String[] args) {
        //similar to List.of(1, 2, 3);

        Flux.just(1, 2, 3)
                .subscribe(Util.subscriber());
    }

}
