package com.practice.sec03.assignment;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StockSubscriber implements Subscriber<Integer> {

    private static final Logger log = LoggerFactory.getLogger(StockSubscriber.class);
    private static int totalBalance = 1000;
    private static int countOfStocks = 0;
    private Subscription subscription;

    @Override
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
        this.subscription = subscription;
    }

    @Override
    public void onNext(Integer price) {
        if(price < 90 && totalBalance >= price) {
            countOfStocks++;
            totalBalance = totalBalance - price;
            log.info("bought a stock at price {}, total stocks {}, remaining balance {}", price, countOfStocks, totalBalance);
        } else if(price > 110) {
            if(countOfStocks > 0) {
                int sellPrice = countOfStocks*price;
                int profit = sellPrice - totalBalance;
                totalBalance = totalBalance + profit;
                log.info("Sold {} stocks at price {} and profit made {}", countOfStocks, price, profit);
                countOfStocks = 0;
            }
        }
    }

    @Override
    public void onError(Throwable throwable) {
        log.info("stock service threw error {}", throwable.getStackTrace());
    }

    @Override
    public void onComplete() {
        log.info("completed giving stock prices");
    }
}
