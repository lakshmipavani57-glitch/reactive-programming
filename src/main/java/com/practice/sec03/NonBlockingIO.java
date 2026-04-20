package com.practice.sec03;

import com.practice.common.AbstractHttpClient;
import com.practice.common.Util;
import com.practice.sec02.client.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NonBlockingIO {

    private static final Logger log = LoggerFactory.getLogger(NonBlockingIO.class);

    public static void main(String[] args) {
        var client = new ExternalServiceClient();

        client.getProductNames()
                .subscribe(Util.subscriber("sub1"));

        client.getProductNames()
                .subscribe(Util.subscriber("sub2"));

        Util.sleepSeconds(6); //we need to make main thread to wait as reactive will be done separate thread and main thread exits immediately
    }
}
