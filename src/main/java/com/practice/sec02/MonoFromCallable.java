package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class MonoFromCallable {

    private static final Logger log = LoggerFactory.getLogger(MonoFromCallable.class);

    public static void main(String[] args) {
        var list = List.of(1, 2, 3);

        Mono.fromSupplier(() -> {
                    try {
                        return sum(list);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .subscribe(Util.subscriber()); //this cannot handle if sum is throwing any checked exception, (we need to handle use try catch)
                                                //we use callable if we want to handle checked exceptions

        Mono.fromCallable(() -> sum(list))
                .subscribe(Util.subscriber()); //no need to explicitly handle checked exceptions
    }

    private static int sum(List<Integer> list) throws Exception{
        log.info("finding sum of {}", list);
        return list.stream().mapToInt(i -> i).sum();
    }
}
