package com.practice.sec02;

import com.practice.common.Util;
import com.practice.sec02.client.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//We are using reactor netty to make non-blocking IO calls
public class NonBlockingIO {

    private static final Logger log = LoggerFactory.getLogger(NonBlockingIO.class);

    public static void main(String[] args) throws InterruptedException {
        var client = new ExternalServiceClient();

        log.info("Starting");
        for(int i=0; i<=5; i++){
            client.getProductName(i)
                    .subscribe(Util.subscriber());
        } //In just 1 second we received all 5 responses (instead of taking 5 seconds 2 for each(1 sec delay for each call),
        //this is no-blocking IO
        //And also all these 5 calls were made by SINGLE THREAD (vins-nio-1)
        //We can give any number 100/200 requests still it completes in 1 second

        Util.sleepSeconds(2); //Putting main thread to sleep so we will be able to see response of other thread which does above http call
    }

    /**
     * What is block method and why we should not use it?
     * block gives actual object
     * when we use block, thread will be blocked until we get value from Mono - so it becomes sequential
     * for(int i=0; i<=5; i++){
     *             client.getProductName(i)
     *                     .block();
     *         }
     */
}
