package com.practice.sec03.assignment;

import com.practice.common.Util;
import com.practice.sec02.client.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StockServiceTest {

    private static final Logger log = LoggerFactory.getLogger(StockServiceTest.class);

    public static void main(String[] args) {
        var client = new ExternalServiceClient();

        client.getPriceChanges()
                .subscribe(new StockSubscriber()); //We only provided custom subscriber so created a new class for the same
                                        //no need to create StockPublisher publisher is handled by flux here

        Util.sleepSeconds(20);
    }
}
