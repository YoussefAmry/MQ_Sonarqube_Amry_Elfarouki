package com.workhive.mq_sonarqube.service;

import com.workhive.mq_sonarqube.entity.Order;

public class OrderService {

    public void process(Order order) {
        if (order != null && order.getAmount() > 0) {
            System.out.println("Processing order: " + order.getId());
        } else {
            System.out.println("Invalid order");
        }
    }
}
