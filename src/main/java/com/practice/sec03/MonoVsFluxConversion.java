package com.practice.sec03;

import com.practice.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * To convert Mono to Flux and vice-versa
 */
public class MonoVsFluxConversion {

    public static void main(String[] args) {
        var flux = Flux.just(1, 2, 3);
        var mono = Mono.just(10);

        var mono1 = flux.next(); //converts flux to mono
        var mono2 = Mono.from(flux); //converts flux to mono
        var flux1 = mono.flux(); //converts mono to flux
        var flux2 = Flux.from(mono); //converts mono to flux

        mono1.subscribe(Util.subscriber());
        mono2.subscribe(Util.subscriber());
        flux1.subscribe(Util.subscriber());
        flux2.subscribe(Util.subscriber());
    }
}
