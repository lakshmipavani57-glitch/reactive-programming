package com.practice.sec02;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoEmptyError {

    private static final Logger log = LoggerFactory.getLogger(MonoEmptyError.class);

    public static void main(String[] args) {
        getUserName(3)
                .subscribe(Util.subscriber());

        //On Error Dropped - Problem
        getUserName(3)
                .subscribe(s -> System.out.println(s)); //Here we will onErrorDropped because we got error from publisher (Mono)
                // but we did not give any impl for error handler in subscribe method here, so it shows on Error - dropped

        getUserName(3).subscribe(s -> System.out.println(s),
                error -> { throw new RuntimeException("Handled error"); });
    }

    private static Mono<String> getUserName(int userId) {
        return switch (userId) {
            case 1 -> Mono.just("Sam");
            case 2 -> Mono.empty(); //similar to returning null / Optional.empty()
            default -> Mono.error(new RuntimeException("Invalid user Id"));
        };
    }
}
