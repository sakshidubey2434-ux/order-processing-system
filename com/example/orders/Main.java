package com.example.orders;

import com.example.exceptions.InvalidOrderException;
import com.example.exceptions.ProcessingException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, "Amit", 500));
        orders.add(new Order(2, "Sakshi", 1200));
        orders.add(new Order(3, "", 300));
        orders.add(new Order(4, "Riya", -50));
        orders.add(new Order(5, "Karan", 700));
        orders.add(new Order(6, "Neha", 900));

        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<String>> results = new ArrayList<>();

        for (Order o : orders) {
            results.add(pool.submit(new OrderProcessor(o)));
        }

        for (int i = 0; i < results.size(); i++) {
            try {
                System.out.println("RESULT: " + results.get(i).get());
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause instanceof InvalidOrderException) {
                    System.out.println("INVALID: " + cause.getMessage());
                } else if (cause instanceof ProcessingException) {
                    System.out.println("FAILED: " + cause.getMessage());
                } else {
                    System.out.println("ERROR: " + cause);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        pool.shutdown();
        System.out.println("All orders handled. Application did not crash.");
    }
}