package com.example.orders;

import com.example.exceptions.InvalidOrderException;
import com.example.exceptions.ProcessingException;
import com.example.util.OrderLogger;
import java.util.concurrent.Callable;

public class OrderProcessor implements Callable<String> {
    private Order order;

    public OrderProcessor(Order order) {
        this.order = order;
    }

    @Override
    public String call() throws InvalidOrderException, ProcessingException {
        OrderLogger.log("Processing order #" + order.getId());

        if (order.getCustomer() == null || order.getCustomer().isEmpty()
                || order.getAmount() <= 0) {
            throw new InvalidOrderException("Order #" + order.getId() + " is invalid");
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ProcessingException("Order #" + order.getId() + " interrupted", e);
        }

        if (order.getId() % 5 == 0) {
            throw new ProcessingException("Payment failed for order #" + order.getId());
        }

        return "Order #" + order.getId() + " processed successfully";
    }
}