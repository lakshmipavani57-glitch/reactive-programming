package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoFromRunnable {

    private static final Logger log = LoggerFactory.getLogger(MonoFromRunnable.class);

    public static void main(String[] args) {
        //fromSupplier similar to - Mono.just after some method execution
        //fromRunnable similar to - Mono.empty after some method execution
        //getProductName(1)
          //      .subscribe(Util.subscriber());

        getProductName(2)
                .subscribe(Util.subscriber());

    }

    private static Mono<String> getProductName(int productid) {
        if(productid == 1) {
            return Mono.fromSupplier(() -> Util.faker().commerce().productName());
        }
        //Before returning empty mono, we are able to do some operation
        return Mono.fromRunnable(() -> notifyMissingProduct(productid));
    }

    private static void notifyMissingProduct(int productId) {
        log.info("saving not available product {} so can be added in future", productId);
    }
}
