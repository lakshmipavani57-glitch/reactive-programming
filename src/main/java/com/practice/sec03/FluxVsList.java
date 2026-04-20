package com.practice.sec03;

import com.practice.common.Util;
import com.practice.sec03.helper.NameGenerator;

/**
 * Flux Vs List
 */
public class FluxVsList {

    public static void main(String[] args) {
        var list = NameGenerator.getNames(5);
        System.out.println(list); //takes time until entire list is ready and then prints list
                                    //this is blocking response

        NameGenerator.getNamesReactive(5)
                .subscribe(Util.subscriber()); //gives streaming response means as soon as it gets one name it prints,
                                            //does not wait for entire list to be ready
    }
}