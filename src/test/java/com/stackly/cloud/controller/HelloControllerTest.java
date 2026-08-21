package com.stackly.cloud.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {

    @Test
    void returnsGreetingWithName() {
        assertEquals("Hello, Akshay!", new HelloController().hello("Akshay"));
    }

    @Test
    void returnsDefaultGreeting() {
        assertEquals("Hello, World!", new HelloController().hello("World"));
    }
}