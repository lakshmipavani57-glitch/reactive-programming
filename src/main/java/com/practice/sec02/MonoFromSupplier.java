package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class MonoFromSupplier {

    private static final Logger log = LoggerFactory.getLogger(MonoFromSupplier.class);

    public static void main(String[] args) {
        var list = List.of(1, 2, 3);
        //Mono.just(sum(list)); //even if we did not subscribe to this mono, still sum() is invoked - its not recommended,
                                //for this purpose we use Mono.supplier - which starts method execution only when we subscribe

        Mono.fromSupplier(() -> sum(list)); //sum wont be executed
        Mono.fromSupplier(() -> sum(list)) //sum will be executed as we did subscribe
                .subscribe(Util.subscriber());
    }

    private static int sum(List<Integer> list){
        log.info("finding sum of {}", list);
        return list.stream().mapToInt(i -> i).sum();
    }
}
