package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

//To create a FLUX from a list or array(type should be of Wrapper class)
public class FluxFromIterableOrArray {

    public static void main(String[] args) {
        var list = List.of(1, 2, 3, 4, 5);
        Flux.fromIterable(list)
                .subscribe(Util.subscriber());

        Integer[] arr = {1, 2, 3};
        Flux.fromArray(arr)
                .subscribe(Util.subscriber());
    }
}
