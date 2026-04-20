package com.practice.common;

import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.LoopResources;

public abstract class AbstractHttpClient {

    private static final String BASE_URL = "http://localhost:7070";
    protected final HttpClient httpClient;

    public AbstractHttpClient() {
        var loopResources = LoopResources.create("vins", 1, true) ; //By default, reactor netty creates one thread per CPU,
        // all our modern laptops have >1 cpu so it creates those many threads,
        // but here we want to have only one thats why overriding this loopresources
        this.httpClient = HttpClient.create().runOn(loopResources).baseUrl(BASE_URL);
    }
}
