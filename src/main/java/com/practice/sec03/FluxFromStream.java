package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * We need to provide supplier of stream for Flux, so we can use for multiple subscribers.
 * If not, stream cannot be re-used and only first subscriber will get data
 */
public class FluxFromStream {

    public static void main(String[] args) {
        var list = List.of(1, 2, 3, 4);
        var stream = list.stream();

        var flux = Flux.fromStream(stream);

        flux.subscribe(Util.subscriber("sub1"));
        flux.subscribe(Util.subscriber("sub2")); //does not get data as stream is closed after first operation

        //to create supplier of stream
        var flux1 = Flux.fromStream(() -> list.stream());

        flux1.subscribe(Util.subscriber("sub3"));
        flux1.subscribe(Util.subscriber("sub4")); //it also gets data
    }
}
