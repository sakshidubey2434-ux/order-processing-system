package com.example.util;

public class OrderLogger {
    public static void log(String message) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + message);
    }
}