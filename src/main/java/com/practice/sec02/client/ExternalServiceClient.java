package com.practice.sec02.client;

import com.practice.common.AbstractHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public class ExternalServiceClient extends AbstractHttpClient {

    private static final Logger log = LoggerFactory.getLogger(ExternalServiceClient.class);

    // When this method is invoked, we create a Mono which is capable of sending a HTTP request.
    // Actual HTTP request is sent only when it is subscribed.
    public Mono<String> getProductName(int productId) {

        return this.httpClient
                .get()
                .uri("/demo01/product/"+ productId)
                .responseContent()
                .asString()
                .next();
    }

    //For returning stream of response by creating a Flux
    //Flux will be created when method invoked and http call will be made after subscription
    public Flux<String> getProductNames() {
        return httpClient
                .get()
                .uri("/demo02/name/stream")
                .responseContent()
                .asString();
    }

    //Stock service client
    public Flux<Integer> getPriceChanges() {
        return this.httpClient.get()
                .uri("/demo02/stock/stream")
                .responseContent()
                .asString()
                .map(Integer::parseInt);
    }
}
