package com.lzp;

import org.junit.jupiter.api.Test;

public class ThredLocalTest {
    private static ThreadLocal<String> local=new ThreadLocal<>();

    public static void main(String[] args){
        local.set("main message");

        new Thread(new Runnable() {
            @Override
            public void run() {

            }
        });

    }
}
