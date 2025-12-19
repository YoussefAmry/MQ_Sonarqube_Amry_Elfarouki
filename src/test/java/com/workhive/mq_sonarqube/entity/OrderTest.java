package com.workhive.mq_sonarqube.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void calculateTotal() {
        User user = new User(1, "Hmida", "hmida@example.com");
        Order order = new Order(1, 100, user);
        assertEquals(100, order.calculateTotal());
    }
}